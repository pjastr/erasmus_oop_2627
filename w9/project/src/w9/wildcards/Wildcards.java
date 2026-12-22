package w9.wildcards;

import java.util.Collection;
import java.util.List;

public final class Wildcards {
    private Wildcards() {
    }

    public static void printAll(Collection<?> items) {         // any element type
        for (Object item : items) {                            // read as Object
            System.out.print(item + " ");
        }
        System.out.println();
        // items.add("x");                       // error: String cannot be converted to CAP#1
    }

    public static double sum(Collection<? extends Number> numbers) {   // producer
        double total = 0;
        for (Number n : numbers) {                             // read as Number
            total += n.doubleValue();
        }
        // numbers.add(1);                       // error: incompatible types: int cannot
        return total;                            // be converted to CAP#1
    }

    public static void addSquares(List<? super Integer> target, int n) {   // consumer
        for (int i = 1; i <= n; i++) {
            target.add(i * i);                   // write an Integer: OK
        }
        Object first = target.getFirst();        // read: only as Object
        System.out.println("first: " + first);
    }

    public static <T> void copy(List<? super T> dest, List<? extends T> src) {   // PECS
        for (T item : src) {
            dest.add(item);
        }
    }
}
