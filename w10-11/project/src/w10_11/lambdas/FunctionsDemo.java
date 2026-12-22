package w10_11.lambdas;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class FunctionsDemo {
    public static void main(String[] args) {
        Supplier<List<String>> newList = () -> List.of("a", "b");     // () -> T
        Consumer<String> print = s -> System.out.println("> " + s);   // T -> void
        Function<Student, String> name = s -> s.name();               // T -> R
        Predicate<Student> good = s -> s.average() >= 4.5;            // T -> boolean
        UnaryOperator<String> shout = s -> s.toUpperCase() + "!";     // T -> T
        BinaryOperator<Double> avg = (a, b) -> (a + b) / 2;           // (T, T) -> T
        BiFunction<String, Integer, String> repeat = (s, n) -> s.repeat(n);   // (T, U) -> R

        Student anna = new Student(1150, "Anna", 4.9);
        print.accept(name.apply(anna));          // > Anna
        System.out.println(good.test(anna));     // true
        System.out.println(shout.apply("java")); // JAVA!
        System.out.println(avg.apply(4.0, 5.0)); // 4.5
        System.out.println(repeat.apply("ab", 3) + " " + newList.get());   // ababab [a, b]
    }
}
