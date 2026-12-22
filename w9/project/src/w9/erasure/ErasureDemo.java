package w9.erasure;

import java.util.ArrayList;
import java.util.List;

public class ErasureDemo {
    static class Holder<T extends Number> {      // erased to Number
        private T value;

        Holder(T value) {
            this.value = value;
        }

        T get() {
            return value;
        }
    }

    public static void main(String[] args) throws NoSuchFieldException {
        List<String> strings = new ArrayList<>();
        List<Integer> numbers = new ArrayList<>();
        System.out.println(strings.getClass() == numbers.getClass());   // true
        System.out.println(strings.getClass().getName());     // java.util.ArrayList

        System.out.println(Holder.class.getDeclaredField("value").getType());
        // class java.lang.Number: the erasure of T

        Holder<Integer> h = new Holder<>(7);
        int x = h.get();                         // compiled as: (Integer) h.get()
        System.out.println(x);                   // 7
    }
}
