public class PrinterAdapter implements Printer {
    private NewPrinter newPrinter;

    public PrinterAdapter(NewPrinter newPrinter) {
        this.newPrinter = newPrinter;
    }

    @Override
    public void print(String text) {
        newPrinter.printColor(text);
    }
}
