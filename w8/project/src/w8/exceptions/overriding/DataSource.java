package w8.exceptions.overriding;

import java.io.IOException;

public interface DataSource {
    String read() throws IOException;            // part of the contract
}
