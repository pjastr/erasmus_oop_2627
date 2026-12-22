package w9.bounds;

import java.util.List;

public class MaxDemo {
    public static void main(String[] args) {
        System.out.println(MaxFinder.max(List.of(3, 9, 4)));          // 9
        System.out.println(MaxFinder.max(List.of("pear", "apple")));  // pear
        // MaxFinder.max(List.of(new Object()));  // error: method max in class MaxFinder
                                                  // cannot be applied to given types

        List<Circle> circles = List.of(new Circle(1), new Circle(2));
        // MaxFinder.max(circles);               // error: inference variable T has
                                                 // incompatible equality constraints Shape,Circle
        System.out.println(MaxFinder.maxFlexible(circles));   // Circle(12.57)

        List<Shape> shapes = List.of(new Circle(1), new Circle(0.5));
        System.out.println(MaxFinder.max(shapes));            // Circle(3.14)
    }
}
