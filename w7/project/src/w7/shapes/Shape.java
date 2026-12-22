package w7.shapes;

public abstract class Shape {
    private final String name;

    protected Shape(String name) {               // called only via super(...)
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double area();               // no body: each concrete
    public abstract double perimeter();          // subclass must provide one

    public final String report() {               // template method
        return name + ": area = " + round(area())
                + ", perimeter = " + round(perimeter());
    }

    private static double round(double value) {
        return Math.round(value * 100) / 100.0;
    }

    @Override
    public String toString() {
        return report();
    }
}
