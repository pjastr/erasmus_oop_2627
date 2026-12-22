package w10_11.lambdas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;

public class WhoCallsDemo {
    public static void main(String[] args) {
        Supplier<String> greeting = () -> {
            System.out.println("  (body runs)");
            return "hello";
        };
        System.out.println("lambda created");    // the body has NOT run yet
        System.out.println(greeting.get());      // now it runs
        System.out.println(greeting.get());      // ...and again

        List<String> names = new ArrayList<>(List.of("Jan", "Anna", "Ewa"));
        Comparator<String> byName = (a, b) -> {
            System.out.println("  compare(" + a + ", " + b + ")");   // called BY sort()
            return a.compareTo(b);
        };
        names.sort(byName);                      // sort decides when and how often
        System.out.println(names);
    }
}
