package w7.isp.fat;

public interface MultiFunctionDevice {           // "fat" interface
    void print(String document);
    String scan();
    void fax(String number, String document);
}
