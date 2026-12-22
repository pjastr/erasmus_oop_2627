package w9.methods;

import java.util.Arrays;
import java.util.List;

public class GenericMethodsDemo {
    public static void main(String[] args) {
        String s = GenericMethods.firstOrDefault(List.of("a", "b"), "none");  // T = String
        int n = GenericMethods.firstOrDefault(List.<Integer>of(), -1);       // T = Integer
        System.out.println(s + " " + n);                                     // a -1

        String[] words = {"x", "y", "z"};
        GenericMethods.swap(words, 0, 2);
        System.out.println(Arrays.toString(words));          // [z, y, x]

        System.out.println(GenericMethods.describe("pi", 3.14));   // pi -> 3.14 (Double)
        System.out.println(GenericMethods.<String, Integer>describe("n", 7));   // explicit

        Integer[] grades = {5, 4, 5, 3};
        System.out.println(GenericMethods.count(grades, 5)); // 2
        // int[] raw = {5, 4};
        // GenericMethods.count(raw, 5);         // error: inference variable T has
        //                                       // incompatible bounds (int is not an Object)

        Object mixed = GenericMethods.firstOrDefault(List.of(1, 2), "none");  // T = ?
        System.out.println(mixed);               // 1: T inferred as a common supertype
    }
}
