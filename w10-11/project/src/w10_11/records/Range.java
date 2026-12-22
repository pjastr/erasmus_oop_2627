package w10_11.records;

public record Range(int from, int to) {          // [from, to)
    public Range {                               // compact constructor
        if (from > to) {                         // validation (lecture 2)
            throw new IllegalArgumentException(from + " > " + to);
        }
    }                                            // fields are assigned after it

    public Range(int to) {                       // an extra constructor
        this(0, to);                             // must call the canonical one
    }

    public static Range of(int from, int length) {   // a static factory
        return new Range(from, from + length);
    }

    public int length() {                        // ordinary methods
        return to - from;
    }

    public boolean contains(int value) {
        return value >= from && value < to;
    }

    public Range withTo(int newTo) {             // "wither": a modified copy
        return new Range(from, newTo);
    }
}
