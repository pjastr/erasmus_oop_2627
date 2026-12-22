package w9.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
        List<String> langs = new ArrayList<>(List.of("C", "Java", "Python"));
        langs.add(1, "C++");                     // insert at index 1
        langs.set(0, "C#");                      // replace
        langs.remove("Python");                  // remove by value
        System.out.println(langs);               // [C#, C++, Java]
        System.out.println(langs.indexOf("Java") + " " + langs.contains("C"));   // 2 false

        List<String> view = langs.subList(0, 2); // a view, not a copy
        view.clear();                            // removes from langs too
        System.out.println(langs);               // [Java]

        LinkedList<String> linked = new LinkedList<>(List.of("b", "c"));
        linked.addFirst("a");                    // O(1) at both ends
        linked.addLast("d");
        System.out.println(linked + " " + linked.getFirst());   // [a, b, c, d] a

        List<Integer> fixed = List.of(1, 2, 3);  // unmodifiable
        try {
            fixed.add(4);
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of(...) is unmodifiable");
        }
    }
}
