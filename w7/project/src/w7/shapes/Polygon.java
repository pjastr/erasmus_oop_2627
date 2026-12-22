package w7.shapes;

public abstract class Polygon extends Shape {    // still abstract
    protected Polygon(String name) {
        super(name);
    }

    protected abstract double[] sides();         // a new abstract step

    @Override
    public double perimeter() {                  // implemented once
        double sum = 0;                          // for all polygons
        for (double side : sides()) {
            sum += side;
        }
        return sum;
    }
    // area() is still abstract here
}
