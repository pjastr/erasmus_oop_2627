package w8.exceptions.overriding;

public class MemorySource implements DataSource {
    private final String text;

    public MemorySource(String text) {
        this.text = text;
    }

    @Override
    public String read() {                       // no exception at all: OK
        return text;
    }
    // public String read() throws Exception     // error: read() in MemorySource
    //                                           // cannot implement read() in DataSource;
    //                                           // overridden method does not throw Exception
}
