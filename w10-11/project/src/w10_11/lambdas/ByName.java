package w10_11.lambdas;

import java.util.Comparator;

public class ByName implements Comparator<Student> {   // step 1: a named class
    @Override
    public int compare(Student a, Student b) {
        return a.name().compareTo(b.name());
    }
}
