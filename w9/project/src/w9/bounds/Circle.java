package w9.bounds;

public final class Circle extends Shape {        // a Comparable<Shape>,
    private final double radius;                 // NOT a Comparable<Circle>

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
