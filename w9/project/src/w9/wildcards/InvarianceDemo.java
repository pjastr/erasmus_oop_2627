package w9.wildcards;

import java.util.ArrayList;
import java.util.List;

public class InvarianceDemo {
    public static void main(String[] args) {
        Integer i = 5;
        Number n = i;                            // OK: Integer IS-A Number

        List<Integer> ints = new ArrayList<>(List.of(1, 2));
        // List<Number> nums = ints;             // error: incompatible types: List<Integer>
                                                 // cannot be converted to List<Number>
        // nums.add(3.14);                       // ...otherwise a Double in ints!

        Integer[] intArray = {1, 2};
        Number[] numArray = intArray;            // arrays are covariant (lecture 6)
        try {
            numArray[0] = 3.14;                  // checked only at runtime
        } catch (ArrayStoreException e) {
            System.out.println("ArrayStoreException: " + e.getMessage());
        }
        System.out.println(n + " " + ints);
    }
}
