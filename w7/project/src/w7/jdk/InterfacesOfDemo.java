package w7.jdk;

import java.util.ArrayList;
import java.util.List;

public class InterfacesOfDemo {
    static List<String> names(Class<?>[] types) {
        List<String> result = new ArrayList<>();
        for (Class<?> t : types) {
            result.add(t.getSimpleName());
        }
        return result;
    }

    public static void main(String[] args) {
        List<Class<?>> classes = List.of(ArrayList.class, String.class, Integer.class);
        for (Class<?> c : classes) {             // interfaces declared directly
            System.out.println(c.getSimpleName() + " extends "
                    + c.getSuperclass().getSimpleName()
                    + " implements " + names(c.getInterfaces()));
        }
    }
}
