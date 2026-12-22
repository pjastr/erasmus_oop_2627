package w7.shapes;

public class AbstractShapesDemo {
    static double totalArea(Shape[] shapes) {    // works for any subclass
        double sum = 0;
        for (Shape s : shapes) {
            sum += s.area();                     // dynamic binding
        }
        return sum;
    }

    public static void main(String[] args) {
        // Shape blob = new Shape("blob");       // error: Shape is abstract;
                                                 //        cannot be instantiated
        Shape[] shapes = {                       // array of an abstract type: OK
            new Circle(1), new Rectangle(2, 3), new Square(2), new Triangle(3, 4, 5)
        };
        for (Shape s : shapes) {
            System.out.println(s.report());
        }
        System.out.println("total area = " + Math.round(totalArea(shapes)));

        Polygon p = new Triangle(3, 4, 5);       // intermediate abstract type
        System.out.println(p.getName() + " " + p.perimeter());
    }
}
