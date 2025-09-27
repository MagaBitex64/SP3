public class Main {
    public static void main(String[] args) {
        Printer oldPrinter = new OldPrinter();
        oldPrinter.print("Hello");

        Printer colorPrinter = new PrinterAdapter(new NewPrinter());
        colorPrinter.print("Hello");
    }
}
