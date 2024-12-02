package Drivers;

import ComponentAPI.CardReader;

public class CardReaderDriver {

    private CardReader cardReader;

    public CardReaderDriver() {
        cardReader = new CardReader();
    }
    public String readCard(){
        //TODO Implement Method
        return "";
    }

    public boolean cardPresent(){
        //TODO Implement Method
        return false;
    }

    public int getCardType(){
        //TODO Implement Method
        return 0;
    }

    public String getCardNumber(){
        //TODO Implement Method
        return "";
    }

    public void eraseEjectCard(){
        //TODO Implement Method
    }

    public void ejectCard(){
        //TODO Implement Method
    }

    public boolean checkFail(){
        //TODO Implement Method
        return false;
    }
}
