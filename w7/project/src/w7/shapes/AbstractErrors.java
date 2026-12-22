package w7.shapes;

// Each commented-out declaration below is a compile error (see the slides).
public class AbstractErrors {

    // abstract class Blob {
    //     abstract double area() { return 0; }  // error: abstract methods
    // }                                         //        cannot have a body

    // class Blob {                              // error: Blob is not abstract and does
    //     abstract double area();               //        not override abstract method
    // }                                         //        area() in Blob

    // abstract class Blob {
    //     double area();                        // error: method area() in Blob is
    // }                                         //        missing a method body, or
                                                 //        should be declared abstract

    // class Hexagon extends Polygon {           // error: Hexagon is not abstract and
    //     Hexagon() { super("hexagon"); }       //        does not override abstract
    //     @Override                             //        method sides() in Polygon
    //     public double area() { return 1; }
    // }

    // abstract final class Blob { }             // error: illegal combination of
                                                 //        modifiers: abstract and final
    // abstract class Blob {
    //     private abstract double area();       // error: illegal combination of
    //     static abstract double unit();        //        modifiers: abstract and private
    //     final abstract double size();         //        (... static, ... final)
    // }

    abstract static class Marker {               // abstract class without
        String hello() {                         // abstract methods: allowed,
            return "hello";                      // it only forbids "new Marker()"
        }
    }

    static class ConcreteMarker extends Marker {
    }

    public static void main(String[] args) {
        Marker m = new ConcreteMarker();
        System.out.println(m.hello());           // hello
    }
}
