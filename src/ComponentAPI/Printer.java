import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.Scanner;

public class Printer {
    private InputHandler handler = InputHandler.getInstance();
    private BufferedWriter writer2;



    private int count = 1;

    boolean printerError;
    public Printer(){
        printerError = false;
        readInput();
    }
    public String print(String s) throws IOException {
        handler.sendToClient("Printer:"+s);
        if(!printerError){
            return s;
        }
        return "";
    }
    public String advance(){
        if(!printerError){
            return "\n\n\n\n";
        }
        return "";
    }
    public boolean checkFail(){
        return printerError;
    }

    private void setFail(){
        printerError = true;
    }

    private void readInput() {
        new Thread(() -> {
            while (true) {
                String idtype = handler.getInput().toLowerCase();
                switch (idtype) {
                    case "print_fail":
                        setFail();
                        break;
                    default:
                        continue;
                }
                handler.clearInput();

            }
        }).start();
    }

}
