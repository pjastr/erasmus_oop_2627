package w9.basics;

public class Box<T> {                            // T: type parameter
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T get() {                             // returns T: no cast needed
        return value;
    }

    public void set(T value) {                   // accepts only T
        this.value = value;
    }

    public boolean isEmpty() {
        return value == null;
    }

    @Override
    public String toString() {
        return "Box[" + value + "]";
    }
}
