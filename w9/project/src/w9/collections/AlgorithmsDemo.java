package w9.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class AlgorithmsDemo {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(5, 3, 9, 1, 5));

        Collections.sort(numbers);                               // [1, 3, 5, 5, 9]
        int pos = Collections.binarySearch(numbers, 9);          // sorted list only
        System.out.println(numbers + " " + pos);                 // [1, 3, 5, 5, 9] 4
        System.out.println(Collections.frequency(numbers, 5));   // 2
        System.out.println(Collections.max(numbers, Comparator.reverseOrder()));   // 1

        Collections.reverse(numbers);
        System.out.println(numbers);                             // [9, 5, 5, 3, 1]
        Collections.shuffle(numbers, new Random(42));            // repeatable shuffle
        System.out.println(numbers.size());                      // 5

        List<String> dashes = Collections.nCopies(3, "-");       // immutable
        System.out.println(String.join("", dashes));             // ---
        System.out.println(Collections.disjoint(numbers, List.of(7, 8)));   // true
    }
}
