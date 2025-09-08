public class MyPrinter {
    public static void main(String[] args) {
        PrinterSetup HPPrinter = new HPPrinterDriver();
        PrinterSetup EpsonPrinter = new EpsonPrinterDriver();

        HPPrinter.getStatus();
        HPPrinter.faxDocument();
        HPPrinter.scanDocument(10);
        HPPrinter.printDocument(5000);
        HPPrinter.printDocument(2);
        HPPrinter.getStatus();

        EpsonPrinter.scanDocument(4999);
        EpsonPrinter.faxDocument();
        EpsonPrinter.getStatus();


    }
}
