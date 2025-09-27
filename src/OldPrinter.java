public class OldPrinter implements Printer {
    @Override
    public void print(String text) {
        System.out.println("Old Printer(black and white):" + text);
    }
}
