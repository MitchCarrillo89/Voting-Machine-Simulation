package BallotMaker;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;


//Plain object for storing propData
public class PropositionLine {
    public String PropositionName;
    public String PropositionChoices;
    public String PropositionOptions;

    public void setPropositionName(String propositionName) {
        PropositionName = propositionName;
    }

    public void setPropositionChoices(String propositionChoices) {
        PropositionChoices = propositionChoices;
    }

    public void setPropositionOptions(String propositionOptions) {
        PropositionOptions = propositionOptions;
    }



    public String getPropositionName() {
        return PropositionName;
    }

    public String getPropositionChoices() {
        return PropositionChoices;
    }

    public String getPropositionOptions() {
        return PropositionOptions;
    }

    PropositionLine(String name, String choices, String options){
        PropositionName=name;
        PropositionChoices=choices;
        PropositionOptions=options;
    }
}
