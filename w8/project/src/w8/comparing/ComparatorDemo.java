package w8.comparing;

import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class ComparatorDemo {
    static void print(String title, List<Student> students) {
        System.out.println(title);
        for (Student s : students) {
            System.out.println("  " + s);
        }
    }

    public static void main(String[] args) {
        List<Student> students = StudentData.sample();

        students.sort(new ByAverageDescending());               // a class
        print("by average, descending:", students);

        students.sort((a, b) -> a.getLastName().compareTo(b.getLastName()));   // lambda
        print("by last name (lambda):", students);

        students.sort(Comparator.comparing(Student::getLastName)   // method references
                .thenComparing(Student::getFirstName));
        print("by last name, then first name:", students);

        students.sort(Comparator.comparingDouble(Student::getAverage).reversed()
                .thenComparing(Comparator.naturalOrder()));       // ties: by index
        print("by average desc, then index:", students);

        students.sort(Comparator.comparing(Student::getFirstName));   // first: secondary key
        students.sort(Comparator.comparing(Student::getLastName));    // then: primary key
        print("two stable sorts:", students);    // the same as thenComparing above

        TreeSet<Student> byName = new TreeSet<>(Comparator.comparing(Student::getLastName));
        byName.addAll(students);                 // Nowak Anna and Nowak Ewa are
        System.out.println(byName.size());       // "equal" for this comparator: 3
    }
}
