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



