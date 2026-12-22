package w9.inspiration;

import java.util.Comparator;

public final class GenericMax {                  // steps 5-7: generic versions
    private GenericMax() {
    }

    // step 5: a type parameter without a bound
    // public static <T> T maxNaive(T[] values) {
    //     T best = values[0];
    //     for (T v : values) {
    //         if (v.compareTo(best) > 0) {      // error: cannot find symbol
    //             best = v;                     //   symbol: method compareTo(T)
    //         }
    //     }
    //     return best;
    // }

    // step 6: T must be comparable with itself
    public static <T extends Comparable<T>> T max(T[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("empty array");
        }
        T best = values[0];
        for (T v : values) {
            if (v.compareTo(best) > 0) {         // OK: T is a Comparable<T>
                best = v;
            }
        }
        return best;
    }

    // step 7: any T, the order comes from outside (lecture 8)
    public static <T> T max(T[] values, Comparator<? super T> order) {
        if (values.length == 0) {
            throw new IllegalArgumentException("empty array");
        }
        T best = values[0];
        for (T v : values) {
            if (order.compare(v, best) > 0) {
                best = v;
            }
        }
        return best;
    }
}
