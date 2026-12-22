package w9.iterators;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class IntRangeDemo {
    public static void main(String[] args) {
        IntRange odd = new IntRange(1, 10, 2);
        for (int x : odd) {                      // for-each uses iterator()
            System.out.print(x + " ");           // 1 3 5 7 9
        }
        System.out.println();

        IntRange small = new IntRange(0, 2, 1);
        for (int a : small) {                    // two independent iterators
            for (int b : small) {
                System.out.print("(" + a + "," + b + ") ");
            }
        }
        System.out.println();                    // (0,0) (0,1) (1,0) (1,1)

        Iterator<Integer> it = new IntRange(0, 1, 1).iterator();   // what for-each does
        System.out.println(it.next() + " " + it.hasNext());       // 0 false
        try {
            it.next();
        } catch (NoSuchElementException e) {
            System.out.println("NoSuchElementException");
        }
    }
}
