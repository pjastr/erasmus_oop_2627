package w10_11.records.shapes;

public final class Shapes {
    private Shapes() {
    }

    public static double area(Shape s) {
        return switch (s) {                      // exhaustive: no default needed
            case Circle(double r) -> Math.PI * r * r;
            case Rectangle(double w, double h) -> w * h;
            case Triangle(double b, double h) -> b * h / 2;
        };
    }

    public static String describe(Shape s) {
        return switch (s) {
            case Circle(var r) when r == 0 -> "a point";          // guard
            case Circle c -> "circle, r = " + c.radius();         // type pattern
            case Rectangle(var w, var h) when w == h -> "square " + w;
            case Rectangle(var w, _) -> "rectangle, width = " + w;   // _ : Java 22
            case Triangle t -> "triangle";
        };
    }
    // without "case Triangle ...": error: the switch expression does not cover
    //                              all possible input values
}
