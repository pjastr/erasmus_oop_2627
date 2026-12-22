package w10_11.lambdas;

import java.util.function.Function;
import java.util.function.IntUnaryOperator;
import java.util.function.Supplier;

public class FunctionFactoryDemo {
    static IntUnaryOperator adder(int n) {       // returns a function
        return x -> x + n;                       // n is captured (closure)
    }

    static Supplier<Integer> counterFrom(int start) {   // a function with its own state
        int[] state = {start};
        return () -> state[0]++;
    }

    public static void main(String[] args) {
        IntUnaryOperator plus5 = adder(5);
        IntUnaryOperator plus10 = adder(10);
        System.out.println(plus5.applyAsInt(1) + " " + plus10.applyAsInt(1));   // 6 11
        System.out.println(plus5.andThen(plus10).applyAsInt(0));                // 15

        Supplier<Integer> ids = counterFrom(100);
        Supplier<Integer> other = counterFrom(1);
        System.out.println(ids.get() + " " + ids.get() + " " + other.get());    // 100 101 1

        Function<Integer, Function<Integer, Integer>> add = a -> b -> a + b;    // currying
        Function<Integer, Integer> add3 = add.apply(3);
        System.out.println(add3.apply(4) + " " + add.apply(1).apply(2));        // 7 3
    }
}
