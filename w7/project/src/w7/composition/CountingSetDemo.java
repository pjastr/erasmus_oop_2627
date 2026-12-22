package w7.composition;

import java.util.HashSet;
import java.util.List;
import java.util.TreeSet;

public class CountingSetDemo {
    public static void main(String[] args) {
        CountingSet hashed = new CountingSet(new HashSet<>());
        hashed.addAll(List.of("red", "green", "blue"));
        hashed.add("red");                       // duplicate: not added
        System.out.println(hashed.size() + " " + hashed.getAddCount());   // 3 4

        CountingSet sorted = new CountingSet(new TreeSet<>());   // other Set
        sorted.addAll(List.of("red", "green", "blue"));
        System.out.println(sorted);              // [blue, green, red]
        // sorted.remove("red");                 // error: cannot find symbol
    }                                            // (only what we exposed)
}
