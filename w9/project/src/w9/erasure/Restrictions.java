package w9.erasure;

import java.util.List;

// Each commented-out line is a compile error (see the slides).
public class Restrictions<T> {
    private T value;
    // private static T shared;                  // error: non-static type variable T
                                                 //        cannot be referenced from a static context
    public Restrictions(T value) {
        this.value = value;
        // T copy = new T();                     // error: unexpected type
                                                 //   required: class, found: type parameter T
        // T[] array = new T[10];                // error: generic array creation
    }

    public boolean check(Object o) {
        // return o instanceof T;                // error: Object cannot be safely cast to T
        return o instanceof List<?>;             // OK: unbounded wildcard
        // return o instanceof List<String>;     // error: Object cannot be safely cast
    }                                            //        to List<String>

    // void print(List<String> list) { }
    // void print(List<Integer> list) { }        // error: name clash: print(List<Integer>)
                                                 // and print(List<String>) have the same erasure

    // class Problem<E> extends Exception { }    // error: a generic class may not
                                                 //        extend java.lang.Throwable
    public T get() {
        return value;
    }
}
