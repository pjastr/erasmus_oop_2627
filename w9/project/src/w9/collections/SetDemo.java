package w9.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {
    public static void main(String[] args) {
        List<String> input = List.of("pear", "apple", "fig", "apple", "kiwi", "pear");

        Set<String> hash = new HashSet<>(input);             // no order guaranteed
        Set<String> linked = new LinkedHashSet<>(input);     // insertion order
        TreeSet<String> tree = new TreeSet<>(input);         // sorted (compareTo)

        System.out.println(hash.size());         // 4: duplicates removed
        System.out.println(linked);              // [pear, apple, fig, kiwi]
        System.out.println(tree);                // [apple, fig, kiwi, pear]

        System.out.println(tree.first() + " " + tree.last());     // apple pear
        System.out.println(tree.headSet("kiwi"));                 // [apple, fig]
        System.out.println(tree.ceiling("b"));                    // fig: >= "b"
        System.out.println(hash.add("fig") + " " + hash.add("plum"));   // false true
    }
}
