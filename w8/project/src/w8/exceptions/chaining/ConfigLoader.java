package w8.exceptions.chaining;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfigLoader {
    public static String load(String fileName) throws ConfigException {
        try {
            return Files.readString(Path.of(fileName));
        } catch (IOException e) {                // low-level detail...
            throw new ConfigException("cannot load configuration " + fileName, e);
        }                                        // ...wrapped, not lost
    }
}
