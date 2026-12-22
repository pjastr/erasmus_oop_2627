package w9.inspiration;

public final class ComparableMax {               // step 4: one method, raw Comparable
    private ComparableMax() {
    }

    @SuppressWarnings({"rawtypes", "unchecked"}) // the compiler warns: unsafe!
    public static Comparable max(Comparable[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("empty array");
        }
        Comparable best = values[0];
        for (Comparable v : values) {
            if (v.compareTo(best) > 0) {         // unchecked call to compareTo(T)
                best = v;
            }
        }
        return best;
    }
    // Object max(Object[] values) is impossible: Object has no compareTo()
}
