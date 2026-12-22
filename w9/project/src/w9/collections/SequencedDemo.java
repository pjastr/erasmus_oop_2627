package w9.collections;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedCollection;
import java.util.SequencedMap;

public class SequencedDemo {
    static <E> String ends(SequencedCollection<E> c) {   // List, Deque, LinkedHashSet...
        return c.getFirst() + ".." + c.getLast();
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3));
        LinkedHashSet<String> set = new LinkedHashSet<>(List.of("x", "y", "z"));
        System.out.println(ends(list) + " " + ends(set));   // 1..3 x..z
        System.out.println(list.reversed());     // [3, 2, 1]: a reversed VIEW

        SequencedMap<String, Integer> map = new LinkedHashMap<>();
        map.put("b", 2);
        map.put("c", 3);
        map.putFirst("a", 1);                    // Java 21
        System.out.println(map + " " + map.firstEntry() + " " + map.lastEntry());
        // {a=1, b=2, c=3} a=1 c=3
    }
}
