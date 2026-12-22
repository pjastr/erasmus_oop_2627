package w10_11.lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class CaptureDemo {
    private int calls = 0;                       // a field: may change

    Predicate<Student> above(double limit) {     // limit: effectively final
        return s -> {
            calls++;                             // OK: this.calls (a field)
            return s.average() > limit;          // captured value of a local variable
        };
    }

    public static void main(String[] args) {
        CaptureDemo demo = new CaptureDemo();
        Predicate<Student> good = demo.above(4.0);       // the lambda outlives the call
        List<Student> result = new ArrayList<>(Student.sample());
        result.removeIf(good.negate());
        System.out.println(result.size() + " " + demo.calls);   // 2 4

        int counter = 0;
        // Runnable r = () -> counter++;         // error: local variables referenced from
                                                 //   a lambda expression must be final or
                                                 //   effectively final
        int[] box = {0};                         // a workaround (use with care!)
        Supplier<Integer> next = () -> ++box[0];
        next.get();
        next.get();
        System.out.println(box[0] + " " + counter);   // 2 0
    }
}
