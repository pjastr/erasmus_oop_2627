package w9.erasure;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class CreationDemo {
    static <T> List<T> filled(int n, Supplier<T> factory) {   // "new T()" via a factory
        List<T> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            result.add(factory.get());
        }
        return result;
    }

    static <T> T create(Class<T> type) throws ReflectiveOperationException {
        return type.getDeclaredConstructor().newInstance();   // a type token
    }

    public static void main(String[] args) throws ReflectiveOperationException {
        List<StringBuilder> builders = filled(3, StringBuilder::new);
        System.out.println(builders.size());                 // 3

        StringBuilder sb = create(StringBuilder.class);      // Class<StringBuilder>
        System.out.println(sb.append("created").reverse());  // detaerc

        List<String> names = List.of("Ala", "Ola");
        String[] array = names.toArray(String[]::new);       // T[] via a factory
        System.out.println(array.length + " " + array.getClass().getSimpleName());
    }
}
