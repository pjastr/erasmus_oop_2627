package w10_11.lambdas;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;

public class SyntaxDemo {
    public static void main(String[] args) {
        Supplier<String> hello = () -> "hello";                  // no parameters
        Function<Integer, Integer> square = x -> x * x;          // one: no parentheses
        BinaryOperator<Integer> add = (a, b) -> a + b;           // two: parentheses
        Function<String, Integer> len = (String s) -> s.length();   // explicit type
        BiFunction<Integer, Integer, Integer> max = (var a, var b) -> a > b ? a : b;  // Java 11
        BiFunction<String, Integer, String> second = (_, n) -> "n = " + n;   // Java 22: unused

        Function<Integer, String> grade = points -> {            // block body
            if (points >= 90) {
                return "5.0";
            }
            return points >= 50 ? "3.0" : "2.0";                 // return is required
        };

        System.out.println(hello.get() + " " + square.apply(7) + " " + add.apply(2, 3));
        System.out.println(len.apply("lambda") + " " + max.apply(4, 9) + " " + second.apply("x", 1));
        System.out.println(grade.apply(95) + " " + grade.apply(40));   // 5.0 2.0
    }
}
