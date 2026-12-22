package w9.inspiration;

import java.util.Comparator;

public class InspirationDemo {
    @SuppressWarnings("rawtypes")                // step 4 uses a raw type on purpose
    public static void main(String[] args) {
        // steps 1-3: overloads, one copy of the code per type
        System.out.println(MaxOverloads.max(new int[] {3, 9, 4}));                  // 9
        System.out.println(MaxOverloads.max(new String[] {"pear", "apple", "fig"})); // pear
        System.out.println(MaxOverloads.max(new Integer[] {3, 9, 4}));              // 9

        // step 4: raw Comparable: casts and runtime errors
        String s = (String) ComparableMax.max(new String[] {"pear", "apple"});      // cast
        System.out.println(s);                                                       // pear
        try {
            ComparableMax.max(new Comparable[] {"pear", 42});   // compiles!
                                                // 42.compareTo("pear") fails
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage().split(" \\(")[0]);
        }

        // steps 6-7: generic methods
        String word = GenericMax.max(new String[] {"pear", "apple", "fig"});   // no cast
        Integer number = GenericMax.max(new Integer[] {3, 9, 4});
        Double real = GenericMax.max(new Double[] {2.5, -1.0});
        System.out.println(word + " " + number + " " + real);                  // pear 9 2.5
        // GenericMax.max(new Object[] {"a", "b"});  // error: no suitable method found
                                                     //        for max(Object[])
        // GenericMax.max(new int[] {3, 9});         // error: no suitable method found
                                                     //        for max(int[])

        String longest = GenericMax.max(new String[] {"fig", "banana", "kiwi"},
                Comparator.comparingInt(String::length));   // any order
        System.out.println(longest);                        // banana
    }
}
