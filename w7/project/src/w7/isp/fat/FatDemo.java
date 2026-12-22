package w7.isp.fat;

public class FatDemo {
    static void archive(MultiFunctionDevice device) {    // compiles for ANY device
        String copy = device.scan();
        System.out.println("archived: " + copy);
    }

    public static void main(String[] args) {
        MultiFunctionDevice printer = new BasicPrinter();
        printer.print("report.pdf");             // printing: report.pdf
        archive(printer);                        // UnsupportedOperationException
    }
}
