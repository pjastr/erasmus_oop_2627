package w7.isp.fat;

public class BasicPrinter implements MultiFunctionDevice {
    @Override
    public void print(String document) {
        System.out.println("printing: " + document);
    }

    @Override
    public String scan() {                       // forced to "implement"
        throw new UnsupportedOperationException("cannot scan");
    }

    @Override
    public void fax(String number, String document) {
        throw new UnsupportedOperationException("cannot fax");
    }
}
