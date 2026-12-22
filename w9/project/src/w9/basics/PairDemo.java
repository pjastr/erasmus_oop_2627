package w9.basics;

import java.util.List;

public class PairDemo {
    public static void main(String[] args) {
        Pair<String, Integer> grade = Pair.of("Anna", 5);   // A, B inferred
        String who = grade.getFirst();
        int mark = grade.getSecond();
        System.out.println(who + " " + mark);        // Anna 5

        Pair<Integer, String> swapped = grade.swap();
        System.out.println(swapped);                 // (5, Anna)

        List<Pair<String, Double>> averages = List.of(
                Pair.of("Anna", 4.9), Pair.of("Jan", 3.8));
        for (Pair<String, Double> p : averages) {
            System.out.println(p.getFirst() + ": " + p.getSecond());
        }
        System.out.println(Pair.of("x", 1).equals(Pair.of("x", 1)));   // true
    }
}
