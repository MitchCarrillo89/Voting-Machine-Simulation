public class Monitor {
    public boolean systemFailed(TamperSensor tamperSensor,
                                SDCard sdCard, Printer printer,
                                Screen screen, CardReader cardReader,
                                Latch latch) {
        // tamper driver
        if (tamperSensor.isTampered()) {
            return true;
        }
        // sd drivers 1-3
        if (sdCard.checkFail()) {
            return true;
        }
        // printer driver
        if (printer.checkFail()) {
            return true;
        }
        // screen driver

        // card driver
        if (cardReader.checkFail()) {
            return true;
        }
        // latch driver
        if (latch.checkFail()) {
            return true;
        }

        return false;
    }



}
