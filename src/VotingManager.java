import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class VotingManager {

    public static void runVotingManager(int debugLevel) throws IOException, InterruptedException {
        CardReader cardReader = new CardReader();
        boolean newProcess = true;
        while(true){

            if(cardReader.cardPresent() && newProcess)
            {
                newProcess = false;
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

                    // Eject card after the voting process completes
                    System.out.println("Ejecting card for voter.");
                    cardReader.eraseEjectCard();

                    // Reset screen for the next voter
                    System.out.println("Resetting screen for the next voter.");

                    System.out.println("Ready for Card Insertion");
                }
            }
            if(!cardReader.cardPresent() && !newProcess){
                newProcess = true;
            }
            Thread.sleep(10);
        }

    }

    public static void main(String[] args) throws IOException, InterruptedException {
        runVotingManager(1);
    }
}