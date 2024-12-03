import java.util.ListIterator;

public class VotingProcess {
    public static Ballot vote(Ballot ballot) throws InterruptedException {
        Screen screen = Screen.getInstance();

        Template intro = new Template();
        intro.setConstraint(0);
        intro.setHeader("Begin Voting");
        intro.setDescription("You are about to begin voting. Select each option you wish to vote for by tapping on the option." +
                "If you wish to deselect an option, tap on it again.");
        intro.setOptions("", "", "", "", "");
        intro.setButtons("", "", "Begin");

        Template outro = new Template();
        outro.setConstraint(0);
        outro.setHeader("End Voting");
        outro.setDescription("You are about to submit your votes. Once done, this cannot be undone.");
        outro.setOptions("", "", "", "", "");
        outro.setButtons("Back", "", "Submit");

        boolean firstTime = true;

        while(true) {
            if(firstTime) {
                firstTime = false;
                screen.showTemplate(intro);
                break;
            }
            Thread.sleep(10);
        }

        boolean confirm = false;
        boolean first = false;
        ListIterator<Template> ballotIterator = ballot.getTemplates();


        while(true) {
            if (screen.exitReady()) {
                if ((boolean) screen.returnTemplate().getButtons(2).getSecond()) {
                    if (confirm) break;
                    if (first) ballotIterator.set(screen.returnTemplate());
                    first = true;
                    if (ballotIterator.hasNext()) {
                        screen.showTemplate(ballotIterator.next());
                    } else {
                        screen.showTemplate(outro);
                        confirm = true;
                    }
                } else {
                    confirm = false;
                    if (ballotIterator.hasPrevious()) {
                        screen.showTemplate(ballotIterator.previous());
                    }
                }
            }
        }

        return ballot;
    }
}
