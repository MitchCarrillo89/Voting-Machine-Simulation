import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static List<Template> templates = new ArrayList<>();


    public static void main(String[] args) throws IOException, InterruptedException {
        InputHandler handler = InputHandler.getInstance();
        Screen screen = new Screen();
        AdminManager adminManager = new AdminManager(screen);

        // Start admin workflow
        int adminID = 12345; // Example admin ID
        adminManager.newAdmin(adminID);
        adminManager.startAdminWorkflow();
        System.out.println("Ready for voters.");

    }
}
//        Screen screen = new Screen();
//        Template base = new Template();
//        base.setConstraint(5);
//        base.setHeader("This is a demo screen");
//        base.setDescription("Its meant to show how the screen functions");
//        base.setOptions("pick","any","one","of","these");
//        base.setButtons("","","Next");
//        templates.add(base);
//        Template nextProp = new Template();
//        nextProp.setConstraint(5);
//        nextProp.setHeader("This is the next screen");
//        nextProp.setDescription("Its meant to show how the screen functions");
//        nextProp.setOptions("pick","any","one","of","these");
//        nextProp.setButtons("Back","","Next");
//        templates.add(nextProp);
//        Template lastProp = new Template();
//        lastProp.setConstraint(1);
//        lastProp.setHeader("This is the next screen");
//        lastProp.setDescription("Its meant to show how the screen functions");
//        lastProp.setOptions("pick","any","one","of","these");
//        lastProp.setButtons("Back","","Confirm");
//        templates.add(nextProp);
//        Template done = new Template();
//        done.setConstraint(1);
//        done.setHeader("You are done voting");
//        done.setDescription("Do something here");
//        done.setOptions("","","","","");
//        done.setButtons("","","");
//
//        int index = 0;
//        while(true){
//            if(screen.exitReady() == true){
//                screen.showTemplate(templates.get(index));
//                break;
//            }
//            Thread.sleep(10);
//        }
//
//        while(true){
//            if(screen.exitReady() == true){
//                if((boolean) screen.returnTemplate().getButtons(0).getSecond()){
//                    index--;
//                    screen.showTemplate(templates.get(index));
//                } else if ((boolean) screen.returnTemplate().getButtons(2).getSecond()){
//                    if ("Next".equals(screen.returnTemplate().getButtons(2).getFirst())){
//                        index++;
//                        screen.showTemplate(templates.get(index));
//                    } else if ("Confirm".equals(screen.returnTemplate().getButtons(2).getFirst())) {
//                        screen.showTemplate(done);
//                        break;
//                    }
//                }
//            }
//            Thread.sleep(10);
//        }




