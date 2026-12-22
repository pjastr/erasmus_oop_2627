package w9.iterators;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class IteratorDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Anna", "Bob", "Cyryl", "Bea"));

        Iterator<String> it = names.iterator();  // explicit iterator
        while (it.hasNext()) {
            String name = it.next();
            if (name.startsWith("B")) {
                it.remove();                     // the safe way to remove
            }
        }
        System.out.println(names);               // [Anna, Cyryl]

        List<String> more = new ArrayList<>(List.of("x", "y", "z"));
        try {
            for (String s : more) {              // hidden iterator
                if (s.equals("x")) {
                    more.remove(s);              // the list changes "behind its back"
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException");
        }

        more.removeIf(s -> s.equals("y"));       // Java 8: the simplest way
        System.out.println(more);                // [z]
    }
}
