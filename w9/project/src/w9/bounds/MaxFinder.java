package w9.bounds;

import java.util.List;

public final class MaxFinder {
    private MaxFinder() {
    }

    // static <T> T maxBroken(List<T> list) {
    //     T best = list.getFirst();
    //     for (T x : list) {
    //         if (x.compareTo(best) > 0) {      // error: cannot find symbol
    //             best = x;                     //   symbol: method compareTo(T)
    //         }
    //     }
    //     return best;
    // }

    public static <T extends Comparable<T>> T max(List<T> list) {   // upper bound
        T best = list.getFirst();
        for (T x : list) {
            if (x.compareTo(best) > 0) {         // OK: T is a Comparable<T>
                best = x;
            }
        }
        return best;
    }

    public static <T extends Comparable<? super T>> T maxFlexible(List<? extends T> list) {
        T best = list.getFirst();                // the signature of Collections.max
        for (T x : list) {
            if (x.compareTo(best) > 0) {
                best = x;
            }
        }
        return best;
    }
}
