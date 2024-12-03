public class Monitor  implements Runnable {
    public static Monitor monitor = new Monitor();


    private boolean isCardReaderFunctional;
    private boolean isScreenFunctional;
    private boolean isSDCardFunctional;
    private boolean isLatchFunctional;
    private boolean isPrinterFunctional;

    // Constructor to initialize the functional status of devices
    public Monitor() {
        isCardReaderFunctional = true;
        isScreenFunctional = true;
        isSDCardFunctional = true;
        isLatchFunctional = true;
        isPrinterFunctional = true;
    }

    public static Monitor getInstance() {
        return monitor;
    }

    public void printerIssue(){
        this.isPrinterFunctional = false;
    }
    public void sdIssue() {
        this.isSDCardFunctional = false;
    }

    @Override
    public void run() {
        while (true) {
            try {
                // Monitor devices' status periodically
                checkDeviceStatus();
                Thread.sleep(1000);  // Delay between status checks
            } catch (InterruptedException e) {
                // Handle thread interruption gracefully
                System.out.println("Monitor thread interrupted");
                break;
            }
        }
    }

    // This method checks the status of all devices and updates the status flags
    private void checkDeviceStatus() {
        // Example checks, you should replace these with actual checks
        isCardReaderFunctional = !CardReader.getInstance().checkFail();
        isScreenFunctional = !Screen.getInstance().checkFail();
        //isSDCardFunctional = SDCard.getInstance().isFunctional();
        //isLatchFunctional = Latch.getInstance().isFunctional();

        // Log or handle failures
        if (!isCardReaderFunctional) {
            System.out.println("Card Reader failure detected!");
        }
        if (!isScreenFunctional) {
            System.out.println("Screen failure detected!");
        }
        if (!isSDCardFunctional) {
            System.out.println("SD Card failure detected!");
        }
        if (!isLatchFunctional) {
            System.out.println("Latch failure detected!");
        }
    }

    // This method returns true if any of the devices have failed, indicating a system failure
    public boolean systemFailed() {
        return !isPrinterFunctional || !isCardReaderFunctional || !isScreenFunctional || !isSDCardFunctional || !isLatchFunctional;
    }
}
