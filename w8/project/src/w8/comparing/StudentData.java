package w8.comparing;

import java.util.ArrayList;
import java.util.List;

public final class StudentData {
    private StudentData() {
    }

    public static List<Student> sample() {       // a new modifiable list each time
        return new ArrayList<>(List.of(
                new Student(1203, "Ewa", "Nowak", 4.5),
                new Student(1007, "Jan", "Kowalski", 3.8),
                new Student(1150, "Anna", "Nowak", 4.9),
                new Student(1099, "Piotr", "Mazur", 3.8)));
    }
}
