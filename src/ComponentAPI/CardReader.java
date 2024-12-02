package ComponentAPI;

import java.util.Scanner;

public class CardReader {


    private boolean cardIn = false;
    private boolean fail = false;
    private String ID = null;
    private cardType type = null;
    private InputHandler handler = InputHandler.getInstance();

    public enum cardType {
        ADMIN, VOTER
    }
    public CardReader() {
        readInput();
    }

    public Boolean cardPresent (){
        return cardIn;
    }

    public cardType getCardType() {
        return type;
    }

    public String getCardNumber() {
        return ID;
    }


    public void ejectCard() {
        if (cardIn) {
            cardIn = false;
        } else {

        }
    }
    public void eraseEjectCard() {
        ejectCard();
        type = null;
        ID = null;
        handler.sendToClient("ejected");


    }

    public boolean checkFail(){
        return fail;
    }


    private void readInput() {
        new Thread(() -> {
            while (true) {
                String idtype = handler.getInput().toLowerCase();
                switch (idtype) {
                    case "id":
                        break;
                    case "a":
                        readCard("a");

                        break;
                    case "v":
                        readCard("v");

                        break;
                    case "type":
                        break;
                    case "eject":
                        eraseEjectCard();
                        break;
                    case "read_fail":
                        setFail();
                        break;
                    default:
                        continue;
                }
                handler.clearInput();

            }
        }).start();
    }
    private synchronized String readCard(String idtype){
        if(!fail) {
            if (cardIn) {
                return null;
            } else {

                cardIn = true;
                if (idtype.equalsIgnoreCase("A")) {
                    type = cardType.ADMIN;
                    generateID();
                    handler.sendToClient("reader:"+idtype +" "+ getCardNumber());
                    return ID;

                } else if (idtype.equalsIgnoreCase("V")) {
                    type = cardType.VOTER;
                    generateID();
                    handler.sendToClient("reader:"+idtype +" "+ getCardNumber());
                    return ID;

                } else {
                    cardIn = false;
                    return null;
                }
            }
        }
        return null;
    }
    private void setFail(){
        eraseEjectCard();
        fail = true;

    }
    private void generateID(){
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

