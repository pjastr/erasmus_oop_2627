package w9.basics;

public class Counter extends Box<Integer> {      // fixes the type argument
    public Counter() {
        super(0);
    }

    public void increment() {
        set(get() + 1);                          // get() returns Integer
    }
}
