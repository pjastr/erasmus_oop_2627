package w10_11.records;

import java.util.ArrayList;
import java.util.List;

public class ImmutabilityDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Anna", "Jan"));
        LeakyCourse leaky = new LeakyCourse("OOP", names);
        Course safe = new Course("OOP", names);

        names.add("Ewa");                        // the caller changes ITS list
        System.out.println(leaky.students());    // [Anna, Jan, Ewa]: changed!
        System.out.println(safe.students());     // [Anna, Jan]

        try {
            safe.students().add("Bob");
        } catch (UnsupportedOperationException e) {
            System.out.println("Course.students() is unmodifiable");
        }

        Scores a = new Scores(new int[] {5, 4});
        Scores b = new Scores(new int[] {5, 4});
        System.out.println(a.equals(b));         // false: arrays compared with ==
        System.out.println(a);                   // Scores[values=[I@...]
    }
}
