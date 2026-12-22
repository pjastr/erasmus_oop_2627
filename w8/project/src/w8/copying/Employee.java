package w8.copying;

public class Employee implements Cloneable {
    private final String name;                   // final: copied by super.clone()
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public Employee(Employee other) {            // copy constructor
        this(other.name, other.salary);
    }

    public void raise(int percent) {
        salary += salary * percent / 100;
    }

    @Override
    public Employee clone() {
        try {
            return (Employee) super.clone();     // creates an object of the
        } catch (CloneNotSupportedException e) { // RUNTIME class (e.g. Manager)
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[" + name + ", " + salary + "]";
    }
}
