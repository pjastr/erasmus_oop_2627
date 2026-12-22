package w10_11.lambdas;

import java.util.function.Supplier;

public class ThisDemo {
    private final String name = "ThisDemo";

    void run() {
        Supplier<String> lambda = () -> this.name;   // this = the enclosing object

        Supplier<String> anonymous = new Supplier<>() {
            private final String name = "anonymous";

            @Override
            public String get() {
                return this.name + " / " + ThisDemo.this.name;   // this = the anonymous object
            }
        };

        System.out.println(lambda.get());        // ThisDemo
        System.out.println(anonymous.get());     // anonymous / ThisDemo

        int x = 1;
        // Supplier<Integer> s = () -> { int x = 2; return x; };   // error: variable x is
        System.out.println(x);                   // already defined in method run()
    }

    public static void main(String[] args) {
        new ThisDemo().run();
    }
}
