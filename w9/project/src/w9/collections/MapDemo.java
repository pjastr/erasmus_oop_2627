package w9.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MapDemo {
    public static void main(String[] args) {
        String text = "to be or not to be";

        Map<String, Integer> counts = new TreeMap<>();       // sorted by key
        for (String word : text.split(" ")) {
            counts.merge(word, 1, Integer::sum);             // add 1 or insert 1
        }
        System.out.println(counts);              // {be=2, not=1, or=1, to=2}
        System.out.println(counts.get("to") + " " + counts.get("java"));   // 2 null
        System.out.println(counts.getOrDefault("java", 0));                 // 0

        Map<Integer, List<String>> byLength = new HashMap<>();   // grouping
        for (String word : counts.keySet()) {
            byLength.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word);
        }
        System.out.println(byLength);            // {2=[be, or, to], 3=[not]}

        for (Map.Entry<String, Integer> e : counts.entrySet()) {   // key + value
            System.out.print(e.getKey() + ":" + e.getValue() + " ");
        }
        System.out.println();
    }
}
