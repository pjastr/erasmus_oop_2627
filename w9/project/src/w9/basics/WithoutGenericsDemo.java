package w9.basics;

public class WithoutGenericsDemo {
    public static void main(String[] args) {
        ObjectBox box = new ObjectBox("Java");
        String text = (String) box.get();        // a cast is always needed
        System.out.println(text.length());       // 4

        box.set(42);                             // compiles: 42 is an Object too
        String oops = (String) box.get();        // ClassCastException at runtime:
        System.out.println(oops);                // Integer cannot be cast to String
    }
}
