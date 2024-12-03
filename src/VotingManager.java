import java.io.IOException;

public class VotingManager {

    private static boolean newProcess = true;

    public static void runVotingManager(int debugLevel) throws IOException, InterruptedException {
        CardReader cardReader = new CardReader();

        while (true) {
            try {
                if (cardReader.cardPresent() && newProcess) {
                    newProcess = false;
                    processCard(cardReader, debugLevel);
                }

                if (!cardReader.cardPresent() && !newProcess) {
                    System.out.println("Card removed, resetting process.");
                    newProcess = true;
                }

                Thread.sleep(10);
            } catch (Exception e) {
                System.err.println("An error occurred in VotingManager: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private static void processCard(CardReader cardReader, int debugLevel) {
        String cardType = cardReader.getCardType().toString();
        String cardNumber = cardReader.getCardNumber();

        System.out.println("Card inserted: Type=" + cardType + ", ID=" + cardNumber);

        switch (cardReader.getCardType()) {
            case ADMIN:
                handleAdminCard(cardNumber, debugLevel);
                break;

            case VOTER:
                handleVoterCard(cardNumber, debugLevel);
                break;

            default:
                System.err.println("Unknown card type detected.");
        }
    }

    private static void handleAdminCard(String cardNumber, int debugLevel) {
        if (debugLevel == 1) {
            System.out.println("Admin card detected. Starting AdminManager...");
        }

        AdminManager adminManager = new AdminManager();
        try {
            adminManager.newAdmin(cardNumber);
        } catch (Exception e) {
            System.err.println("Error handling Admin card: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void handleVoterCard(String cardNumber, int debugLevel) {
        if (debugLevel == 1) {
            System.out.println("Voter card detected. Starting Voting...");
        }

        Voting voting = new Voting();
        try {
            voting.newVoter(cardNumber);

            if (voting.votingDone()) {
                System.out.println("Voting process completed for voter ID: " + cardNumber);
            }
        } catch (Exception e) {
            System.err.println("Error during voting process: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        int debugLevel = 1; // Adjust debug level as needed
        System.out.println("VotingManager started with debug level: " + debugLevel);
        runVotingManager(debugLevel);
    }
}