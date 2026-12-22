package w7.jdk;

import java.util.List;

public class RangeDemo {
    public static void main(String[] args) {
        List<Integer> r = new Range(3, 8);       // programming to the interface

        System.out.println(r);                   // [3, 4, 5, 6, 7]
        System.out.println(r.contains(5));       // true
        System.out.println(r.indexOf(6));        // 3
        System.out.println(r.subList(1, 3));     // [4, 5]
        System.out.println(r.equals(List.of(3, 4, 5, 6, 7)));   // true
        int sum = 0;
        for (int x : r) {                        // iterator() from AbstractList
            sum += x;
        }
        System.out.println(sum);                 // 25
        r.add(8);                                // UnsupportedOperationException
    }
}
