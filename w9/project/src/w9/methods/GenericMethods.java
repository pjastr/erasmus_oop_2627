package w9.methods;

import java.util.List;

public final class GenericMethods {
    private GenericMethods() {
    }

    public static <T> T firstOrDefault(List<T> list, T defaultValue) {
        return list.isEmpty() ? defaultValue : list.getFirst();
    }

    public static <T> void swap(T[] array, int i, int j) {   // any reference array
        T tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }

    public static <K, V> String describe(K key, V value) {  // two type parameters
        return key + " -> " + value + " (" + value.getClass().getSimpleName() + ")";
    }

    public static <T> int count(T[] array, T target) {     // uses equals()
        int result = 0;
        for (T element : array) {
            if (element.equals(target)) {
                result++;
            }
        }
        return result;
    }
}
