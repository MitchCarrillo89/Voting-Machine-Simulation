import java.io.IOException;

public class VoteRecording {
    public static void submitVote(Ballot ballot){
        try {
            Printer.print(ballot.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
            // TODO notify monitor
        }

        SDCard sdCard = new SDCard("voteStore.txt", 'W');
        try {
            sdCard.writeFile(ballot.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
            // TODO notify monitor
        }
    }
}
