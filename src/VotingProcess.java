import java.util.ListIterator;

public class VotingProcess {
    public static Ballot vote(Ballot ballot) throws InterruptedException {
        Screen screen = Screen.getInstance();

        // Intro Template
        Template intro = new Template();
        intro.setConstraint(0);
        intro.setHeader("Begin Voting");
        intro.setDescription("You are about to begin voting. Tap each option to select or deselect.");
        intro.setOptions("", "", "", "", "");
        intro.setButtons("", "", "Begin");

        // Outro Template
        Template outro = new Template();
        outro.setConstraint(0);
        outro.setHeader("End Voting");
        outro.setDescription("Submit your votes. Once submitted, changes cannot be made.");
        outro.setOptions("", "", "", "", "");
        outro.setButtons("Back", "", "Submit");

        // Show intro first
        while (true) {
            if (screen.exitReady()) {
                screen.showTemplate(intro);
                break;
            }
            Thread.sleep(10);
        }

        boolean confirm = false;
        boolean first = false;
        ListIterator<Template> ballotIterator = ballot.getTemplates();

        // Voting process
        while (true) {
            if (screen.exitReady()) {

                // Ensure currentTemplate is not null
                if (screen.returnTemplate() == null) {
                    System.err.println("Error: No template is currently active.");
                    continue;
                }

                if ((boolean) screen.returnTemplate().getButtons(2).getSecond()) { // "Next" or "Submit" button
                    if (confirm) {
                        while (!screen.exitReady()) {
                            Thread.sleep(10); // Wait until user acknowledges the end template
                        }
                        break; // Exit after showing the endTemplate
                    }
                    if (first) {
                        System.out.println("Saving user selection for: " + screen.returnTemplate().getHeader());
                        ballotIterator.set(screen.returnTemplate()); // Save user selection
                    }
                    first = true;

                    if (ballotIterator.hasNext()) {
                        screen.showTemplate(ballotIterator.next());
                    } else {
                        screen.showTemplate(outro);
                        confirm = true;
                    }
                } else if ((boolean) screen.returnTemplate().getButtons(0).getSecond()) { // "Back" button
                    confirm = false;
                    if (ballotIterator.hasPrevious()) {
                        screen.showTemplate(ballotIterator.previous());
                    }
                }
            }
        }

        System.out.println("Voting process complete.");
        System.out.println("Returning filled ballot.");
        System.out.println(ballot);

        return ballot;
    }
}
