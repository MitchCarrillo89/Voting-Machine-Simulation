import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static List<Template> templates = new ArrayList<>();;



    public static void main(String[] args) throws IOException, InterruptedException {
        InputHandler handler = InputHandler.getInstance();
        Screen screen = new Screen();
        Template base = new Template();
        base.setConstraint(5);
        base.setHeader("This is a demo screen");
        base.setDescription("Its meant to show how the screen functions");
        base.setOptions("pick","any","one","of","these");
        base.setButtons("select","any","button");
        while(true){
            if(screen.exitReady() == true){
                screen.showTemplate(base);
                break;
            }
            System.out.print("");//needed so the jvm doesnt shut down while loop(i think). its dumb i know but it works
        }




    }




}



