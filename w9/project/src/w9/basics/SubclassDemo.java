package w9.basics;

public class SubclassDemo {
    public static void main(String[] args) {
        NamedBox<Double> pi = new NamedBox<>("pi", 3.14);
        Box<Double> box = pi;                    // NamedBox<Double> IS-A Box<Double>
        System.out.println(box);                 // pi=3.14

        Counter c = new Counter();
        c.increment();
        c.increment();
        Box<Integer> b = c;                      // Counter IS-A Box<Integer>
        System.out.println(b.get());             // 2
        // Box<String> s = c;                    // error: incompatible types:
                                                 // Counter cannot be converted to Box<String>
    }
}
