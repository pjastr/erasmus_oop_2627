package w10_11.records.shapes;

import java.util.List;
import w10_11.records.Point;

public class PatternsDemo {
    record Line(Point from, Point to) { }        // a record of records

    static double length(Object o) {
        if (o instanceof Line(Point(var x1, var y1), Point(var x2, var y2))) {   // nested
            return Math.hypot(x2 - x1, y2 - y1);
        }
        return 0;
    }

    public static void main(String[] args) {
        Object o = new Point(3, 4);
        if (o instanceof Point(int x, int y)) {  // record pattern (Java 21)
            System.out.println(x + y);           // 7
        }
        System.out.println(length(new Line(new Point(0, 0), new Point(3, 4))));   // 5.0

        List<Shape> shapes = List.of(new Circle(1), new Rectangle(2, 2),
                new Rectangle(3, 1), new Triangle(4, 3), new Circle(0));
        for (Shape s : shapes) {
            System.out.println(Shapes.describe(s) + ": " + Math.round(Shapes.area(s) * 100) / 100.0);
        }
    }
}
