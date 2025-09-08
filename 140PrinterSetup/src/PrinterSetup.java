public abstract class PrinterSetup implements Printer1, Printer2 {
    int PAGEFAX = 1000;
    int counter = COUNTER;
    int pagescan = PAGESCAN;

    @Override
    public void scanDocument(int document) {
        if(pagescan > 0){
            pagescan -= document;
            System.out.println("Scanning Document : " + document + " Pages");
            System.out.println("Scanning Document Completed");
        }
        else {
            System.out.println("Can not scan document");
        }
    }

    @Override
    public void faxDocument() {
        if (PAGEFAX > 0){
            PAGEFAX--;
            System.out.println("Sending Fax...");
            System.out.println("Sending Fax Completed");
        }
        else {
            System.out.println("Can not send Fax");
        }
    }

    @Override
    public void printDocument(int document) {
        if(counter > 0){
            counter -= document;
            System.out.println("Printing Document : " + document + " Pages");
            System.out.println("Printing Document Completed");
        }
        else {
            System.out.println("Can not print document");
        }
    }

    @Override
    public void getStatus() {
        System.out.println("จำนวนหน้าที่เหลือของ Printer : " + counter);
        System.out.println("จำนวนหน้าที่เหลือของ Scanner : " + pagescan);
        System.out.println("จำนวนหน้าที่เหลือของ Fax : " + PAGEFAX);
    }

}
