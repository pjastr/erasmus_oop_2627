package w8.exceptions.overriding;

import java.io.FileNotFoundException;

public class FileSource implements DataSource {
    private final String fileName;

    public FileSource(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public String read() throws FileNotFoundException {   // narrower: OK
        throw new FileNotFoundException(fileName);
    }
}
