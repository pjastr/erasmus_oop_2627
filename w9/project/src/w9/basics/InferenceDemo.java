package w9.basics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InferenceDemo {
    public static void main(String[] args) {
        Map<String, List<Integer>> grades = new HashMap<>();   // diamond (Java 7)
        var names = new ArrayList<String>();     // var (Java 10): type on the right
        names.add("Anna");

        var unknown = new ArrayList<>();         // ArrayList<Object>!
        unknown.add("text");
        unknown.add(42);                         // compiles: anything goes
        // String s = unknown.get(0);            // error: incompatible types:
                                                 //        Object cannot be converted to String
        grades.put("Anna", List.of(5, 4));
        System.out.println(grades + " " + names + " " + unknown);
    }
}
