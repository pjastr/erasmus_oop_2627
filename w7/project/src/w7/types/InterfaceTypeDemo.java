package w7.types;

import w7.members.Sensor;
import w7.members.Thermometer;
import w7.shapes.Circle;
import w7.shapes.Shape;

public class InterfaceTypeDemo {
    public static void main(String[] args) {
        Sensor[] sensors = {new Thermometer(20), new Thermometer(-5)};  // array
        Object o = sensors[0];
        if (o instanceof Sensor s) {             // interface in a type pattern
            System.out.println(s.describe());    // 20.0 C
        }

        Shape shape = new Circle(1);             // Shape: abstract, not final
        System.out.println(shape instanceof Sensor);   // false, but compiles:
                                                 // a subclass of Shape could
                                                 // implement Sensor
        Circle circle = new Circle(1);           // Circle: final
        // circle instanceof Sensor              // error: incompatible types:
        // Sensor x = (Sensor) circle;           // Circle cannot be converted
                                                 // to Sensor
        Sensor y = (Sensor) shape;               // compiles, but at runtime:
        System.out.println(y.read());            // ClassCastException
    }
}
