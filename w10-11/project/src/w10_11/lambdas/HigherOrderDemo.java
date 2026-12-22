package w10_11.lambdas;

import java.util.List;

public class HigherOrderDemo {
    public static void main(String[] args) {
        List<Student> students = Student.sample();

        List<Student> good = HigherOrder.filter(students, s -> s.average() >= 4.0);
        List<String> names = HigherOrder.map(good, Student::name);
        System.out.println(names);                                   // [Ewa, Anna]

        List<Double> averages = HigherOrder.map(students, Student::average);
        double total = HigherOrder.reduce(averages, 0.0, Double::sum);
        System.out.println(Math.round(total / averages.size() * 100) / 100.0);   // 4.1

        List<Integer> lengths = HigherOrder.map(List.of("ab", "abc"), String::length);
        System.out.println(lengths);                                 // [2, 3]
        System.out.println(HigherOrder.reduce(List.of("a", "b", "c"), "", String::concat));   // abc
    }
}
