package w10_11.lambdas;

import java.util.function.IntBinaryOperator;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;

public class PrimitiveFunctionsDemo {
    public static void main(String[] args) {
        IntPredicate even = n -> n % 2 == 0;             // int -> boolean, no Integer
        IntUnaryOperator twice = n -> 2 * n;             // int -> int
        IntBinaryOperator multiply = (a, b) -> a * b;    // (int, int) -> int
        ToIntFunction<String> length = String::length;   // T -> int
        ToDoubleFunction<Student> average = Student::average;   // T -> double

        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            if (even.test(i)) {
                sum += twice.applyAsInt(i);              // applyAsInt: a different name
            }
        }
        System.out.println(sum);                         // 60
        System.out.println(multiply.applyAsInt(6, 7));   // 42
        System.out.println(length.applyAsInt("lambda"));  // 6
        System.out.println(average.applyAsDouble(new Student(1, "X", 4.0)));   // 4.0
    }
}
