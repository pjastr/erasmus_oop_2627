package w7.isp;

import java.util.List;

public class IspDemo {
    static void printAll(List<Printer> printers, String document) {
        for (Printer p : printers) {
            p.print(document);
        }
    }

    static void archive(Scanner scanner) {       // only devices that can scan
        System.out.println("archived: " + scanner.scan());
    }

    public static void main(String[] args) {
        OfficeMachine office = new OfficeMachine();
        printAll(List.of(new SimplePrinter(), office), "report.pdf");
        archive(office);                         // archived: scan-1.png
        // archive(new SimplePrinter());         // error: incompatible types:
                                                 // SimplePrinter cannot be
                                                 // converted to Scanner
    }
}
