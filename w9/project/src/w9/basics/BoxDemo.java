package w9.basics;

public class BoxDemo {
    public static void main(String[] args) {
        Box<String> name = new Box<>("Java");    // T = String (diamond: <>)
        String text = name.get();                // no cast
        System.out.println(text.length());       // 4
        // name.set(42);                         // error: incompatible types:
                                                 //        int cannot be converted to String
        Box<Integer> number = new Box<>(42);     // T = Integer: the same class
        int n = number.get() + 1;                // auto-unboxing
        System.out.println(n);                   // 43

        Box<Box<String>> nested = new Box<>(name);   // a type argument can be generic
        System.out.println(nested);              // Box[Box[Java]]
        System.out.println(nested.get().get());  // Java
    }
}
