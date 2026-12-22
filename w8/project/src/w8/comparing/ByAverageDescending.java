package w8.comparing;

import java.util.Comparator;

public class ByAverageDescending implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {   // two arguments
        return Double.compare(b.getAverage(), a.getAverage());   // b, a: descending
    }
}
