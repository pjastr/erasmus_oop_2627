package w9.iterators;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorDemo {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(List.of("one", "two", "three"));

        ListIterator<String> it = words.listIterator();
        while (it.hasNext()) {
            int i = it.nextIndex();
            String w = it.next();
            it.set(w.toUpperCase());             // replace the current element
            if (i == 0) {
                it.add("1.5");                   // insert after the current element
            }
        }
        System.out.println(words);               // [ONE, 1.5, TWO, THREE]

        while (it.hasPrevious()) {               // backwards
            System.out.print(it.previous() + " ");   // THREE TWO 1.5 ONE
        }
        System.out.println();
    }
}
