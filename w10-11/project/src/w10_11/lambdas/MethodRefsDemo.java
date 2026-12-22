package w10_11.lambdas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import w10_11.records.Point;

public class MethodRefsDemo {
    public static void main(String[] args) {
        Function<String, Integer> parse = Integer::parseInt;        // 1. static method
        Consumer<Object> out = System.out::println;                 // 2. method of a GIVEN object
        String prefix = "Dr ";
        UnaryOperator<String> title = prefix::concat;               // 2. bound: prefix.concat(s)
        Function<String, String> upper = String::toUpperCase;       // 3. method of the ARGUMENT
        Comparator<String> ignoreCase = String::compareToIgnoreCase;   // 3. (a, b) -> a.cIC(b)
        Supplier<List<String>> newList = ArrayList::new;            // 4. constructor
        BiFunction<Integer, Integer, Point> point = Point::new;     // 4. record constructor
        IntFunction<int[]> newArray = int[]::new;                   // 4. array constructor

        out.accept(parse.apply("41") + 1);                  // 42
        out.accept(title.apply("Nowak") + " " + upper.apply("java"));   // Dr Nowak JAVA
        List<String> names = newList.get();
        names.addAll(List.of("ewa", "Anna", "jan"));
        names.sort(ignoreCase);
        out.accept(names);                                  // [Anna, ewa, jan]
        out.accept(point.apply(1, 2) + " " + newArray.apply(3).length);   // Point[x=1, y=2] 3
    }
}
