package w10_11.lambdas;

import java.util.function.Function;
import java.util.function.Predicate;

public class TargetTypingDemo {
    public static void main(String[] args) {
        Predicate<String> p = s -> s.isBlank();          // the SAME lambda text...
        Validator v = s -> s.isBlank();                  // ...three different types
        Function<String, Boolean> f = s -> s.isBlank();

        System.out.println(p.test(" ") + " " + v.isValid(" ") + " " + f.apply(" "));
        // p = v;                                // error: incompatible types:
                                                 //   Validator cannot be converted to Predicate<String>
        p = v::isValid;                          // adapting: a method reference

        // Object o = () -> 42;                  // error: incompatible types:
                                                 //   Object is not a functional interface
        // var g = x -> x + 1;                   // error: cannot infer type for local variable g
                                                 //   (lambda expression needs an explicit target-type)
        Validator shortName = Validator.maxLength(5).and(s -> !s.isBlank());
        System.out.println(shortName.isValid("Anna") + " " + shortName.isValid("Maksymilian"));
        System.out.println(p.test("x"));         // false
    }
}
