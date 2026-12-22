package w9.erasure;

import java.util.ArrayList;
import java.util.List;

public class RawTypeDemo {
    @SuppressWarnings({"rawtypes", "unchecked"})     // warnings hidden ON PURPOSE
    static void addAnything(List list) {             // raw type: no type argument
        list.add(42);                                // warning: unchecked call
    }

    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Anna");
        addAnything(names);                          // heap pollution: an Integer
        System.out.println(names);                   // [Anna, 42]  in a List<String>
        System.out.println(names.size());            // 2

        String second = names.get(1);                // ClassCastException HERE,
        System.out.println(second);                  // far away from the cause
    }
}
