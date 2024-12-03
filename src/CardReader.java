public class CardReader {
    // Singleton instance
    private static final CardReader instance = new CardReader();

    private volatile boolean cardIn = false;
    private boolean fail = false;
    private String ID = null;
    private cardType type = null;
    private InputHandler handler = InputHandler.getInstance();

    public enum cardType {
        ADMIN, VOTER
    }

    // Private constructor to enforce singleton pattern
    private CardReader() {
        readInput();
    }

    // Public accessor for the singleton instance
    public static CardReader getInstance() {
        return instance;
    }

    public synchronized Boolean cardPresent() {
        return cardIn;
    }

    public cardType getCardType() {
        return type;
    }

    public String getCardNumber() {
        return ID;
    }

    public synchronized void ejectCard() {
        if (cardIn) {
            cardIn = false;
        }
    }

    public synchronized void eraseEjectCard() {
        ejectCard();
        type = null;
        ID = null;
        handler.sendToClient("ejected");
    }

    public boolean checkFail() {
        return fail;
    }

    private void readInput() {
        new Thread(() -> {
            System.out.println("Ready for Card Insertion:");
            while (true) {
                String idtype = handler.getInput().toLowerCase();
                switch (idtype) {
                    case "id":
                        System.out.println("Card ID: " + getCardNumber());
                        break;
                    case "a":
                        readCard("a");
                        break;
                    case "v":
                        readCard("v");
                        break;
                    case "type":
                        System.out.println("The card type: " + getCardType());
                        break;
                    case "eject":
                        eraseEjectCard();
                        break;
                    case "f2":
                        setFail();
                        break;
                    default:
                        continue;
                }
                handler.clearInput();
            }
        }).start();
    }

    private synchronized String readCard(String idtype) {
        if (!fail) {
            if (cardIn) {
                System.out.println("There is already a card in the machine.");
                return null;
            } else {
                cardIn = true;
                if (idtype.equalsIgnoreCase("A")) {
                    type = cardType.ADMIN;
                    generateID();
                    System.out.println(idtype + " " + ID);
                    handler.sendToClient("reader:" + idtype + " " + getCardNumber());
                    return ID;
                } else if (idtype.equalsIgnoreCase("V")) {
                    type = cardType.VOTER;
                    generateID();
                    System.out.println(idtype + " " + ID);
                    handler.sendToClient("reader:" + idtype + " " + getCardNumber());
                    return ID;
                } else {
                    cardIn = false;
                    return null;
                }
            }
        }
        return null;
    }

    private void setFail() {
        eraseEjectCard();
        fail = true;
        System.out.println("Forced the card reader to fail!");
    }

    private void generateID() {
        String AlphaNumericString = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "0123456789"
                + "abcdefghijklmnopqrstuvxyz";
        StringBuilder sb = new StringBuilder(11);
        for (int i = 0; i < 10; i++) {
            int index = (int) (AlphaNumericString.length() * Math.random());
            sb.append(AlphaNumericString.charAt(index));
        }
        ID = sb.toString();
    }
}
