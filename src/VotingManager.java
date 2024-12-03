import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class VotingManager {

    public static void runVotingManager(int debugLevel) throws IOException, InterruptedException {
        CardReader cardReader = new CardReader();

        while(true){
            if(cardReader.cardPresent())
            {
                if(cardReader.getCardType() == CardReader.cardType.ADMIN){
                    if (debugLevel == 1)
                        System.out.println("Running Admin");
                    AdminManager adminManager = new AdminManager();
                    adminManager.newAdmin(cardReader.getCardNumber());
                } else {
                    if (debugLevel == 1)
                        System.out.println("Running Voter");
                    Voting voting = new Voting();
                    voting.newVoter(cardReader.getCardNumber());
                }
            }
            Thread.sleep(10);
        }

    }

    public static void main(String[] args) throws IOException, InterruptedException {
        runVotingManager(1);
    }
}
