package w10_11.lambdas;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class CompositionDemo {
    public static void main(String[] args) {
        Function<String, String> trim = String::trim;
        Function<String, String> upper = String::toUpperCase;
        Function<String, Integer> length = String::length;

        Function<String, Integer> pipeline = trim.andThen(upper).andThen(length);   // left to right
        Function<String, String> sameAsAndThen = upper.compose(trim);                // trim first
        System.out.println(pipeline.apply("  java  "));          // 4
        System.out.println(sameAsAndThen.apply("  java  "));     // JAVA

        Predicate<String> empty = String::isEmpty;
        Predicate<String> longWord = s -> s.length() > 5;
        Predicate<String> keep = Predicate.not(empty).and(longWord.negate());   // Java 11: not
        List<String> words = List.of("", "map", "lambda", "for", "");
        System.out.println(HigherOrder.filter(words, keep));     // [map, for]
        System.out.println(HigherOrder.filter(words, empty.or(longWord)));   // [, lambda, ]

        Function<Integer, Integer> id = Function.identity();     // x -> x
        System.out.println(id.andThen(x -> x * 2).apply(21));    // 42
    }
}
