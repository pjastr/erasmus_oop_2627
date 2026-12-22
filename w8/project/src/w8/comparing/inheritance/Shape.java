package w8.comparing.inheritance;

public abstract class Shape implements Comparable<Shape> {
    public abstract double area();

    @Override
    public final int compareTo(Shape other) {    // one order for the whole hierarchy
        return Double.compare(area(), other.area());
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + Math.round(area() * 100) / 100.0 + ")";
    }
}
