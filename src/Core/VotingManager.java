package Core;

import ComponentAPI.CardReader;
import MonitorComponents.MonitorDriver;

public class VotingManager {

    private CardReader cardReader;
    private MonitorDriver monitorDriver;

    public VotingManager() {
        cardReader = new CardReader();
        monitorDriver = new MonitorDriver();
    }
    public void powerOnMachine() {
        if(!cardReader.isOpperation()) {

        }
    }
}
