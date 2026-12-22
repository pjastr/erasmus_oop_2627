package w9.basics;

import java.util.ArrayList;
import java.util.List;

public class BoxingDemo {
    public static void main(String[] args) {
        // List<int> numbers;                    // error: unexpected type
                                                 //   required: reference, found: int
        List<Integer> numbers = new ArrayList<>();
        numbers.add(127);                        // autoboxing: Integer.valueOf(127)
        numbers.add(127);
        numbers.add(128);
        numbers.add(128);

        System.out.println(numbers.get(0) == numbers.get(1));        // true: cache
        System.out.println(numbers.get(2) == numbers.get(3));        // false!
        System.out.println(numbers.get(2).equals(numbers.get(3)));   // true

        int sum = 0;
        for (int n : numbers) {                  // auto-unboxing
            sum += n;
        }
        System.out.println(sum);                 // 510

        numbers.add(null);
        try {
            int last = numbers.getLast();        // unboxing null
            System.out.println(last);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: unboxing null");
        }
    }
}
