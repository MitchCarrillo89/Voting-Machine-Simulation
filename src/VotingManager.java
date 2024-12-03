import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class VotingManager {

    public static void runVotingManager(int debugLevel) throws IOException, InterruptedException {
        CardReader cardReader = CardReader.getInstance();
        boolean newProcess = true;
        AdminManager adminManager = new AdminManager();

        // Start the monitor thread
        Monitor monitor = new Monitor();
        Thread monitorThread = new Thread(monitor);
        monitorThread.start();

        while(true){
            if (monitor.systemFailed()) {
                System.out.println("System failed before voting.");
                break;
            }

            if(Screen.getInstance().exitReady()){
                showIntro(adminManager);
                break;
            }
            Thread.sleep(10);
        }

        while(true) {

            if (cardReader.cardPresent() && newProcess) {
                newProcess = false;
                if (cardReader.getCardType() == CardReader.cardType.ADMIN) {
                    if (debugLevel == 1)
                        System.out.println("Running Admin");

                    adminManager.newAdmin(cardReader.getCardNumber());
                    adminManager.startAdminWorkflow();
                } else {
                    if (debugLevel == 1)
                        System.out.println("Running Voter");
                    Voting voting = new Voting();
                    voting.newVoter(cardReader.getCardNumber());
                }
            }
            if (!cardReader.cardPresent() && !newProcess) {
                newProcess = true;
                showIntro(adminManager);
            }

            if (monitor.systemFailed()) {
                System.out.println("System failure detected during voting.");
                break;
            }

            Thread.sleep(10);
        }


    }

    public static void main(String[] args) throws IOException, InterruptedException {
        runVotingManager(1);
    }

    private static void showIntro(AdminManager adminManager) {
        Template intro = new Template();
        if(adminManager.isVotingClosed()){
            intro.setHeader("VOTING IS CLOSED");
            intro.setDescription("This voting machine is curently closed.");
        } else {
            intro.setHeader("VOTING IS OPEN");
            intro.setDescription("Insert your voter card to begin.");
        }
        intro.setConstraint(0);
        intro.setOptions("", "", "", "", "");
        intro.setButtons("", "", "");

        Screen.getInstance().showTemplate(intro);
    }
}

