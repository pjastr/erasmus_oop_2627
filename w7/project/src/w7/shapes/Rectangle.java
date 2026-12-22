package w7.shapes;

public class Rectangle extends Polygon {         // concrete class
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        this("rectangle", width, height);
    }

    protected Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    protected double[] sides() {
        return new double[] {width, height, width, height};
    }
}
