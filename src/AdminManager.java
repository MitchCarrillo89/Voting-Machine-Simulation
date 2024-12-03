import java.util.ArrayList;
import java.util.List;

public class AdminManager {
    private String currentAdminID;
    private boolean votingOpen = false;
    private boolean votingClosed = true;
    private boolean adminCompleted = false;
    private final Screen screen = Screen.getInstance();
    private final List<Template> templates;

    public AdminManager() {
        this.templates = new ArrayList<>();
        setupTemplates();
    }

    // Admin login and initialization
    public void newAdmin(String ID) {
        currentAdminID = ID;
        System.out.println("Admin logged in with ID: " + ID);
        screen.showTemplate(templates.getFirst()); // Show admin starting template
    }

    public boolean adminDone() {
        return adminCompleted;
    }

    public synchronized boolean isVotingOpen() {
        return votingOpen;
    }

    public synchronized boolean isVotingClosed() {
        return votingClosed;
    }

    public void failureDetected() {
        System.out.println("Failure detected. Notifying admin...");
        votingOpen = false;
        votingClosed = true;
        screen.showTemplate(templates.get(2)); // Failure handling screen
    }

    public void startAdminWorkflow() throws InterruptedException {
        int index = 0; // Start with the admin panel
        Latch latch = new Latch();

        Template currentTemplate = templates.get(index);
        while(true){
            if(screen.exitReady()){
                screen.showTemplate(templates.get(index));
                break;
            }
            Thread.sleep(10);
        }

        while (true) {
            if (screen.exitReady()) {


                // Debugging, print current template and options
                System.out.println("Current Template: " + currentTemplate.getHeader());
                for (int i = 0; i < 5; i++) {
                    System.out.println("Option " + i + ": " + currentTemplate.getOptions(i).getFirst());
                }

                // Handle admin panel actions
                if (index == 0) { // Admin panel
                    if ((boolean) screen.returnTemplate().getButtons(0).getSecond()) { // Exit button clicked
                        if ("EXIT".equals(screen.returnTemplate().getButtons(0).getFirst())) {
                            System.out.println("Exiting admin workflow...");
                            CardReader.getInstance().ejectCard();
                            break; // Exit the workflow
                        }
                    }
                    if ((boolean)screen.returnTemplate().getOptions(0).getSecond()) {
                        System.out.println("Open Voting selected. Transitioning to confirmation panel...");
                        index = 1; // Move to confirmation panel
                        continue;
                    } else if ((boolean)(screen.returnTemplate().getOptions(1).getSecond())) {
                        System.out.println("Close Voting selected. Transitioning to confirmation panel...");
                        index = 2; // Move to confirmation panel
                        continue;
                    } else if ((boolean)(screen.returnTemplate().getOptions(2).getSecond())) {
                        System.out.println("Report Failure selected. Transitioning to failure screen...");
                        index = 3; // Move to failure screen
                        continue;
                    } else if ((boolean)(screen.returnTemplate().getOptions(3).getSecond())) {
                        System.out.println("Open Latch selected. Transition to Open Latch screen...");
                        latch.unlock();
                        if (latch.checkFail()) {
                            System.out.println("Latch error detected. Cannot unlock.");
                            index = 3;
                        } else {
                            index = 4;
                        }
                        continue;

                    } else if ((boolean)(screen.returnTemplate().getOptions(4).getSecond())) {
                        System.out.println("Close Latch selected. Transition to Close Latch screen...");
                        latch.lock();
                        if (latch.checkFail()) {
                            System.out.println("Latch error detected. Cannot lock.");
                            index = 3;
                        } else {
                            index = 5;
                        }
                        continue;
                    }
                } else if (index == 1 || index == 2 || index == 4 || index == 5) { // Confirmation panel
                    if ((boolean) screen.returnTemplate().getButtons(0).getSecond()) { // "Back" button clicked
                        System.out.println("Returning to setup panel...");
                        index = 0; // Move back to the admin panel
                        continue;
                    } else if ((boolean) screen.returnTemplate().getButtons(2).getSecond()) { // "Finish" button clicked
                        if(index == 1) openVoting();
                        else if(index == 2) closeVoting();
                        if ("FINISH".equals(screen.returnTemplate().getButtons(2).getFirst())) {
                            System.out.println("Admin setup complete. Voting started.");
                            CardReader.getInstance().ejectCard();
                            break; // Exit the workflow
                        }
                    }
                } else if (index == 3) { // Failure screen
                    if ((boolean) screen.returnTemplate().getButtons(2).getSecond()) { // "OK" button clicked
                        if ("OK".equals(screen.returnTemplate().getButtons(2).getFirst())) {
                            System.out.println("Returning to admin panel...");
                            index = 0; // Return to the admin panel
                            //currentTemplate = templates.get(index);
                            continue;
                        }
                    }
                }
                currentTemplate = templates.get(index);
                screen.showTemplate(currentTemplate);
                System.out.println("current temp at end of loop:"+currentTemplate.getHeader());
            }
            Thread.sleep(10);
        }
    }



    private void openVoting() {
        if (!votingOpen) {
            votingOpen = true;
            votingClosed = false;
            System.out.println("Voting is now open.");
        }
    }

    private void closeVoting() {
        if (!votingClosed) {
            votingClosed = true;
            votingOpen = false;
            System.out.println("Voting is now closed.");
        }
    }

    private void setupTemplates() {
        // Admin panel screen
        Template adminPanel = new Template();
        adminPanel.setConstraint(1);
        adminPanel.setHeader("Admin Panel");
        adminPanel.setDescription("Choose an action to configure the machine.");
        adminPanel.setOptions("Open Voting", "Close Voting", "Report Failure", "Open Latches", "Close Latches");
        adminPanel.setButtons("EXIT", "", "CONFIRM");
        templates.add(adminPanel);

        // Confirmation panel screen
        Template confirmationPanel = new Template();
        confirmationPanel.setConstraint(1);
        confirmationPanel.setHeader("Confirmation Panel");
        confirmationPanel.setDescription("Voting has started, and latches are secure.");
        confirmationPanel.setOptions("", "", "", "", "");
        confirmationPanel.setButtons("BACK", "", "FINISH");
        templates.add(confirmationPanel);

        // Confirmation panel screen
        Template confirmationClosePanel = new Template();
        confirmationClosePanel.setConstraint(1);
        confirmationClosePanel.setHeader("Confirmation Close Panel");
        confirmationClosePanel.setDescription("Voting has ended, and latches are released.");
        confirmationClosePanel.setOptions("", "", "", "", "");
        confirmationClosePanel.setButtons("BACK", "", "FINISH");
        templates.add(confirmationClosePanel);

        // Failure handling screen
        Template failureScreen = new Template();
        failureScreen.setConstraint(1);
        failureScreen.setHeader("System Failure");
        failureScreen.setDescription("A system failure has been detected. Please resolve it.");
        failureScreen.setOptions("", "", "", "", "");
        failureScreen.setButtons("", "", "OK");
        templates.add(failureScreen);

        // Open Latch handling screen
        Template openLatch = new Template();
        openLatch.setConstraint(1);
        openLatch.setHeader("Open Latches");
        openLatch.setDescription("You will open the latches for the voting machine");
        openLatch.setOptions("", "", "", "", "");
        openLatch.setButtons("BACK", "", "OPEN");
        templates.add(openLatch);

        // Close Latch handling screen
        Template closeLatch = new Template();
        closeLatch.setConstraint(1);
        closeLatch.setHeader("Close Latches");
        closeLatch.setDescription("You will close the latches for the voting machine");
        closeLatch.setOptions("", "", "", "", "");
        closeLatch.setButtons("BACK", "", "CLOSE");
        templates.add(closeLatch);
    }

}


