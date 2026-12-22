package w7.isp;

public class SimplePrinter implements Printer {  // only what it can do
    @Override
    public void print(String document) {
        System.out.println("printing: " + document);
    }
}
