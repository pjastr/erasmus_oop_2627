package w7.jdk;

import java.util.AbstractList;
import java.util.Objects;

public class Range extends AbstractList<Integer> {      // numbers from..to-1
    private final int from;
    private final int to;

    public Range(int from, int to) {
        if (from > to) {
            throw new IllegalArgumentException(from + " > " + to);
        }
        this.from = from;
        this.to = to;
    }

    @Override
    public Integer get(int index) {                      // 1 of 2 abstract methods
        Objects.checkIndex(index, size());
        return from + index;
    }

    @Override
    public int size() {                                  // 2 of 2 abstract methods
        return to - from;
    }
}
