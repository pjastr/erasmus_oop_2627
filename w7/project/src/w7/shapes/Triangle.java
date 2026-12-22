package w7.shapes;

public final class Triangle extends Polygon {
    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        super("triangle");
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("not a triangle");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {                       // Heron's formula
        double p = perimeter() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    protected double[] sides() {
        return new double[] {a, b, c};
    }
}
