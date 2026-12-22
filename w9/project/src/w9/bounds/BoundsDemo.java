package w9.bounds;

import java.math.BigDecimal;

public class BoundsDemo {
    // T must be a Number AND a Comparable<T>; the class goes first
    static <T extends Number & Comparable<T>> T clampMax(T value, T limit) {
        return value.compareTo(limit) > 0 ? limit : value;
    }
    // <T extends Comparable<T> & Number>   // error: interface expected here

    public static void main(String[] args) {
        Statistics<Integer> grades = new Statistics<>();
        grades.add(5);
        grades.add(4);
        int first = grades.first();              // T = Integer
        System.out.println(grades.average() + " " + first);   // 4.5 5

        Statistics<Double> temps = new Statistics<>();
        temps.add(21.5);
        System.out.println(temps.average());     // 21.5
        // Statistics<String> words;             // error: type argument String is not
                                                 // within bounds of type-variable T
        System.out.println(clampMax(120, 100));  // 100
        System.out.println(clampMax(new BigDecimal("2.5"), BigDecimal.TEN));   // 2.5
        System.out.println(clampMax(3.5, 3.0));  // 3.0
    }
}
