package w7.isp;

public class OfficeMachine implements Printer, Scanner, Fax {
    private int pages;

    @Override
    public void print(String document) {
        System.out.println("office printing: " + document);
    }

    @Override
    public String scan() {
        return "scan-" + (++pages) + ".png";
    }

    @Override
    public void fax(String number, String document) {
        System.out.println("fax to " + number + ": " + document);
    }
}
