package w10_11.lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;

public final class HigherOrder {                 // methods that take behaviour
    private HigherOrder() {
    }

    public static <T> List<T> filter(List<T> items, Predicate<? super T> keep) {
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (keep.test(item)) {               // WHAT to keep comes from outside
                result.add(item);
            }
        }
        return result;
    }

    public static <T, R> List<R> map(List<T> items, Function<? super T, ? extends R> f) {
        List<R> result = new ArrayList<>();
        for (T item : items) {
            result.add(f.apply(item));           // HOW to transform comes from outside
        }
        return result;
    }

    public static <T> T reduce(List<T> items, T start, BinaryOperator<T> combine) {
        T result = start;
        for (T item : items) {
            result = combine.apply(result, item);
        }
        return result;
    }
}
