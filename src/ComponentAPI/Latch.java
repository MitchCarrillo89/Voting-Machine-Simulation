public class Latch {
    // Private field to store the state of the latch
    private boolean isLocked;
    private boolean latchError;
    private InputHandler handler = InputHandler.getInstance();


    public Latch() {
        isLocked = false;
        latchError = false;
        readInput();
    }

    // Method to lock the latch
    public void lock() {
        if (!latchError) {
            isLocked = true;
        }
    }
    private void readInput() {
        new Thread(() -> {
            while (true) {
                String idtype = handler.getInput().toLowerCase();
                switch (idtype) {
                    case "latch":
                        break;
                    default:
                        continue;
                }
                handler.clearInput();

            }
        }).start();
    }
    public void unlock() {
        if (!latchError) {
            isLocked = false;
        }
    }
    public boolean isLocked() {
        return isLocked;
    }
    public boolean checkFail(){ return latchError; }
}
