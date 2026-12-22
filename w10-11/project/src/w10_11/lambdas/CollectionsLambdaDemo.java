package w10_11.lambdas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class CollectionsLambdaDemo {
    public static void main(String[] args) {
        List<Student> students = Student.sample();
        students.removeIf(s -> s.average() < 3.5);                   // Collection
        students.sort(Comparator.comparingDouble(Student::average).reversed());   // List
        students.forEach(s -> System.out.print(s.name() + " "));     // Iterable
        System.out.println();                                        // Anna Ewa Jan

        List<String> words = new ArrayList<>(List.of("lambda", "record", "stream"));
        words.replaceAll(String::toUpperCase);                       // List
        System.out.println(words);                                   // [LAMBDA, RECORD, STREAM]

        Map<Character, List<String>> byFirst = new TreeMap<>();
        for (String w : List.of("ala", "ola", "adam", "ewa")) {
            byFirst.computeIfAbsent(w.charAt(0), k -> new ArrayList<>()).add(w);   // Map
        }
        byFirst.forEach((k, v) -> System.out.print(k + "=" + v + " "));   // BiConsumer
        System.out.println();                                        // a=[ala, adam] e=[ewa] o=[ola]

        Map<String, Integer> counts = new TreeMap<>();
        for (String w : "to be or not to be".split(" ")) {
            counts.merge(w, 1, Integer::sum);                        // BiFunction
        }
        counts.replaceAll((k, v) -> v * 10);
        System.out.println(counts);                                  // {be=20, not=10, or=10, to=20}
    }
}
