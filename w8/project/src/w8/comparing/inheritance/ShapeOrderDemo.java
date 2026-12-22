package w8.comparing.inheritance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ShapeOrderDemo {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>(List.of(
                new Square(2), new Circle(1), new Square(1.5), new Circle(0.5)));
        Collections.sort(shapes);                // Comparable<Shape>: by area
        System.out.println(shapes);
        // [Circle(0.79), Square(2.25), Circle(3.14), Square(4.0)]

        List<Circle> circles = new ArrayList<>(List.of(new Circle(2), new Circle(1)));
        Collections.sort(circles);               // OK: Circle is a Comparable<Shape>
        circles.sort(Comparator.comparingDouble(Circle::getRadius).reversed());
        System.out.println(circles);             // [Circle(12.57), Circle(3.14)]
    }
}
