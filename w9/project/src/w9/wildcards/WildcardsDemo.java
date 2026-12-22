package w9.wildcards;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class WildcardsDemo {
    public static void main(String[] args) {
        Wildcards.printAll(List.of(1, 2, 3));            // 1 2 3
        Wildcards.printAll(Set.of("only"));              // only

        List<Integer> ints = List.of(1, 2, 3);
        List<Double> doubles = List.of(0.5, 1.5);
        System.out.println(Wildcards.sum(ints));         // 6.0
        System.out.println(Wildcards.sum(doubles));      // 2.0

        List<Number> numbers = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        Wildcards.addSquares(numbers, 3);                // first: 1
        Wildcards.addSquares(objects, 2);                // first: 1
        System.out.println(numbers + " " + objects);     // [1, 4, 9] [1, 4]

        Wildcards.copy(objects, doubles);                // T = Double (or Number)
        System.out.println(objects);                     // [1, 4, 0.5, 1.5]
        // Wildcards.addSquares(new ArrayList<Double>(), 2);   // error: ArrayList<Double>
                                                        // cannot be converted to List<? super Integer>
    }
}
