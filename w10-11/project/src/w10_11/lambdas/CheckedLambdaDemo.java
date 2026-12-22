package w10_11.lambdas;

import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Function;

public class CheckedLambdaDemo {
    public static void main(String[] args) {
        // Function<Path, String> read = p -> Files.readString(p);
        //   error: unreported exception IOException; must be caught or declared to be thrown

        IOFunction<Path, String> read = Files::readString;   // OK: our interface throws
        Function<Path, String> safeRead = IOFunction.unchecked(read);

        try {
            HigherOrder.map(List.of(Path.of("missing.txt")), safeRead);
        } catch (UncheckedIOException e) {
            System.out.println("cause: " + e.getCause().getClass().getSimpleName());
        }                                        // cause: NoSuchFileException
    }
}
