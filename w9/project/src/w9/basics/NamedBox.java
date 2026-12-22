package w9.basics;

public class NamedBox<T> extends Box<T> {        // the subclass stays generic
    private final String label;

    public NamedBox(String label, T value) {
        super(value);
        this.label = label;
    }

    @Override
    public String toString() {
        return label + "=" + get();
    }
}
