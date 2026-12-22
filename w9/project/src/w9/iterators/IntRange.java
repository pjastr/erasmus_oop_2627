package w9.iterators;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class IntRange implements Iterable<Integer> {   // usable in for-each
    private final int from;                      // inclusive
    private final int to;                        // exclusive
    private final int step;

    public IntRange(int from, int to, int step) {
        if (step <= 0) {
            throw new IllegalArgumentException("step must be positive: " + step);
        }
        this.from = from;
        this.to = to;
        this.step = step;
    }

    @Override
    public Iterator<Integer> iterator() {        // a NEW iterator every time
        return new RangeIterator(from, to, step);
    }

    private static class RangeIterator implements Iterator<Integer> {
        private int current;                     // the iteration state
        private final int to;
        private final int step;

        RangeIterator(int from, int to, int step) {
            this.current = from;
            this.to = to;
            this.step = step;
        }

        @Override
        public boolean hasNext() {
            return current < to;
        }

        @Override
        public Integer next() {
            if (!hasNext()) {
                throw new NoSuchElementException();   // the contract of next()
            }
            int value = current;
            current += step;
            return value;
        }
    }
}
