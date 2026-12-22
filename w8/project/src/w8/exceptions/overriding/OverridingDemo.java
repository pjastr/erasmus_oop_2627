package w8.exceptions.overriding;

import java.io.IOException;
import java.util.List;

public class OverridingDemo {
    public static void main(String[] args) {
        List<DataSource> sources = List.of(new MemorySource("hello"), new FileSource("data.txt"));
        for (DataSource s : sources) {
            try {
                System.out.println("read: " + s.read());    // the interface: IOException
            } catch (IOException e) {
                System.out.println("failed: " + e);
            }
        }
        MemorySource m = new MemorySource("no try needed");
        System.out.println(m.read());            // static type MemorySource: no throws
    }
}
