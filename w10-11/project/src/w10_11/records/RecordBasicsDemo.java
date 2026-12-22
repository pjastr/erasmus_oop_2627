package w10_11.records;

import java.util.HashSet;
import java.util.Set;

public class RecordBasicsDemo {
    public static void main(String[] args) {
        Point p = new Point(3, 4);               // canonical constructor
        Point q = new Point(3, 4);

        System.out.println(p.x() + " " + p.y()); // 3 4: accessors, not getX()
        System.out.println(p);                   // Point[x=3, y=4]
        System.out.println(p.equals(q));         // true: compares components
        System.out.println(p == q);              // false: two objects
        System.out.println(p.hashCode() == q.hashCode());   // true

        Set<Point> visited = new HashSet<>();
        visited.add(p);
        System.out.println(visited.contains(new Point(3, 4)));   // true

        PointClass old = new PointClass(3, 4);
        System.out.println(old + " " + old.getX());   // PointClass[x=3, y=4] 3
        // p.x = 5;                              // error: x has private access in Point
    }                                            //   (no setters: fields are private final)
}
