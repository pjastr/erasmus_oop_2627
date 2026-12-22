package w10_11.lambdas;

import java.util.Comparator;
import java.util.List;

public class EvolutionDemo {
    public static void main(String[] args) {
        List<Student> students = Student.sample();

        students.sort(new ByName());                         // 1. named class

        students.sort(new Comparator<Student>() {            // 2. anonymous class
            @Override
            public int compare(Student a, Student b) {
                return a.name().compareTo(b.name());
            }
        });

        students.sort((a, b) -> a.name().compareTo(b.name()));   // 3. lambda

        students.sort(Comparator.comparing(Student::name));  // 4. method reference

        System.out.println(students.getFirst().name());      // Anna (every version)

        Comparator<Student> anonymous = new Comparator<>() { // Java 9: <> allowed here
            @Override
            public int compare(Student a, Student b) {
                return Double.compare(a.average(), b.average());
            }
        };
        System.out.println(anonymous.getClass().getName());  // w10_11.lambdas.EvolutionDemo$2
    }
}
