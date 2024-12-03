public class Screen {
    // Singleton instance
    private static final Screen instance = new Screen();

    private boolean userDone = false;

    private Template current;
    private InputHandler handler = InputHandler.getInstance();

    // Private constructor to enforce singleton pattern
    private Screen() {
        readInput();
    }

    // Public accessor for the singleton instance
    public static Screen getInstance() {
        return instance;
    }

    public boolean checkFail() {
        return false;
    }

    public void showTemplate(Template template) {
        userDone = false;
        handler.sendToClient(template);
    }

    public synchronized boolean exitReady() {
        return userDone;
    }

    public synchronized Template returnTemplate() {
        return current;
    }

    private void readInput() {
        new Thread(() -> {
            while (true) {
                String idtype = handler.getInput().toLowerCase();
                switch (idtype) {
                    case "template_done":
                        userDone = true;
                        current = handler.getTemplate();
                        break;
                    default:
                        continue;
                }
                handler.clearInput();
            }
        }).start();
    }
}
