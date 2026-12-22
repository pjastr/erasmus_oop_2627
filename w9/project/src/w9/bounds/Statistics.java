package w9.bounds;

import java.util.ArrayList;
import java.util.List;

public class Statistics<T extends Number> {      // bounded class parameter
    private final List<T> values = new ArrayList<>();

    public void add(T value) {
        values.add(value);
    }

    public double average() {
        double sum = 0;
        for (T v : values) {
            sum += v.doubleValue();              // a method of Number
        }
        return values.isEmpty() ? 0 : sum / values.size();
    }

    public T first() {                           // still returns T, not Number
        return values.getFirst();
    }
}
