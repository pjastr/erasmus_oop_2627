package w9.bounds;

public abstract class Shape implements Comparable<Shape> {   // lecture 8
    public abstract double area();

    @Override
    public final int compareTo(Shape other) {
        return Double.compare(area(), other.area());
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + Math.round(area() * 100) / 100.0 + ")";
    }
}
