package w9.basics;

public class ObjectBox {                         // before Java 5: Object everywhere
    private Object value;

    public ObjectBox(Object value) {
        this.value = value;
    }

    public Object get() {
        return value;
    }

    public void set(Object value) {
        this.value = value;
    }
}
