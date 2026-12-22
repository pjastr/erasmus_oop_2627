package w8.comparing;

public class Student implements Comparable<Student> {
    private final int index;                     // student ID: unique
    private final String firstName;
    private final String lastName;
    private final double average;

    public Student(int index, String firstName, String lastName, double average) {
        this.index = index;
        this.firstName = firstName;
        this.lastName = lastName;
        this.average = average;
    }

    public int getIndex() { return index; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public double getAverage() { return average; }

    @Override
    public int compareTo(Student other) {        // natural order: by index
        return Integer.compare(index, other.index);
    }

    @Override
    public boolean equals(Object o) {            // consistent with compareTo:
        return o instanceof Student s && index == s.index;   // the same field
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(index);
    }

    @Override
    public String toString() {
        return lastName + " " + firstName + " (" + index + ", " + average + ")";
    }
}
