package w10_11.records;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

public class RecordsWithTypesDemo {
    public static void main(String[] args) {
        List<Version> versions = new ArrayList<>(List.of(
                Version.parse("1.10.0"), Version.parse("1.9.2"), Version.parse("1.10.0")));
        Collections.sort(versions);              // Comparable<Version>
        System.out.println(versions);            // [1.9.2, 1.10.0, 1.10.0]
        System.out.println(new TreeSet<>(versions).size());   // 2: compareTo == 0 <=> equals

        Pair<String, Integer> p = Pair.of("Anna", 5);
        System.out.println(p + " " + p.swap());  // Pair[first=Anna, second=5] Pair[first=5, second=Anna]
        System.out.println(p.equals(Pair.of("Anna", 5)));     // true

        record Result(String name, double average) { }   // a LOCAL record
        List<Result> results = new ArrayList<>();
        results.add(new Result("Jan", 3.8));
        results.add(new Result("Anna", 4.9));
        results.sort((a, b) -> Double.compare(b.average(), a.average()));
        System.out.println(results.getFirst().name());   // Anna
    }
}
