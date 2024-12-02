package BallotMaker;

import javafx.scene.control.ListView;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import BallotMaker.PropositionLine;

public class PrintToFile {
    ListView<PropositionLine> props ;
    String fileName;
    String ballotName ;
    public PrintToFile(ListView<PropositionLine> props, String fileName, String ballotName) {
        this.props = props;
        this.fileName = fileName;
        this.ballotName = ballotName;
    }

    public void print() {
        String fileName = this.fileName +".txt";
        try (BufferedWriter writef = new BufferedWriter(new FileWriter(fileName))) {
            StringBuilder out = new StringBuilder();
            out.append(ballotName+"\n");
            String[] options;
            for (PropositionLine prop : props.getItems()) {
                options = prop.getPropositionOptions().split(";");
                out.append(prop.getPropositionName()+", "+prop.getPropositionChoices()+", ");
                // add options to the output string
                for (String option : options) {
                    out.append(option.trim()).append(", ");
                }
                // remove trailing comma and space
                out.deleteCharAt(out.length()-2);
                out.append("\n");
            }
            writef.write(String.valueOf(out));
            writef.newLine();
            writef.flush();
            System.out.println("Printed ballot to "+fileName);
        } catch (IOException e) {
            System.out.println("Error writing to file");
        }
    }
}
