package w10_11.lambdas;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.function.Function;

@FunctionalInterface
public interface IOFunction<T, R> {              // like Function, but may throw IOException
    R apply(T t) throws IOException;

    static <T, R> Function<T, R> unchecked(IOFunction<T, R> f) {   // an adapter
        return t -> {
            try {
                return f.apply(t);
            } catch (IOException e) {
                throw new UncheckedIOException(e);   // lecture 8: wrap with the cause
            }
        };
    }
}
