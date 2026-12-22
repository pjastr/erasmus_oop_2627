package w8.comparing.inheritance;

public final class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
// public final class Circle extends Shape implements Comparable<Circle> {
// error: Comparable cannot be inherited with different arguments: <Circle> and <Shape>
