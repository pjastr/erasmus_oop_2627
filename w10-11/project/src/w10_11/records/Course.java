package w10_11.records;

import java.util.List;

public record Course(String name, List<String> students) {
    public Course {
        students = List.copyOf(students);        // defensive, unmodifiable copy
    }                                            // (lecture 3-4)
}
