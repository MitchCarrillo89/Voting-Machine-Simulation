import java.io.IOException;

public class VoteRecording {
    public static void submitVote(Ballot ballot){
        System.out.println("Submitting vote");
        try {
            Printer.print(ballot.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
            // TODO notify monitor
        }

        SDCard sdCard = new SDCard("resources/voteStore.txt", 'W');
        try {
            sdCard.openFileForWriting();
            sdCard.writeFile(ballot.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
            // TODO notify monitor
        }
    }
}
