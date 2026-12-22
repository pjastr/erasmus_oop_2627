package w8.exceptions.basics;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CheckedDemo {
    // static String loadBroken(String file) {
    //     return Files.readString(Path.of(file));  // error: unreported exception
    // }                                            // IOException; must be caught
                                                    // or declared to be thrown
    static String load(String file) throws IOException {   // 1. declare
        return Files.readString(Path.of(file));
    }

    static String loadOrEmpty(String file) {     // 2. catch
        try {
            return load(file);
        } catch (IOException e) {
            System.out.println("cannot read: " + e.getClass().getSimpleName()
                    + " " + e.getMessage());
            return "";
        }
    }

    public static void main(String[] args) {
        String text = loadOrEmpty("missing.txt");   // cannot read: NoSuchFileException
        System.out.println("length = " + text.length());   // length = 0
    }
}
