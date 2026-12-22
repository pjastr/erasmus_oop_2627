package w10_11.lambdas;

import java.util.ArrayList;
import java.util.List;

public record Student(int index, String name, double average) {   // lecture 8, as a record
    public static List<Student> sample() {       // a new modifiable list each time
        return new ArrayList<>(List.of(
                new Student(1203, "Ewa", 4.5),
                new Student(1007, "Jan", 3.8),
                new Student(1150, "Anna", 4.9),
                new Student(1099, "Piotr", 3.2)));
    }
}
