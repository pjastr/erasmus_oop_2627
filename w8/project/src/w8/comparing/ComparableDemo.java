package w8.comparing;

import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

public class ComparableDemo {
    public static void main(String[] args) {
        List<Student> students = StudentData.sample();

        Collections.sort(students);              // natural order: compareTo()
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("max: " + Collections.max(students).getIndex());   // 1203

        TreeSet<Student> set = new TreeSet<>(students);     // sorted set
        System.out.println("first: " + set.first().getIndex());               // 1007

        Student a = students.get(0);
        Student b = students.get(1);
        System.out.println(a.compareTo(b) < 0);  // true: a before b
        System.out.println(a.compareTo(a));      // 0
    }
}
