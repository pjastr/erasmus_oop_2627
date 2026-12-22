package w7.members;

public class MembersDemo {
    public static void main(String[] args) {
        Sensor s = new Thermometer(21.46);
        System.out.println(s.describe());               // 21.5 C
        System.out.println(Sensor.ABSOLUTE_ZERO);       // -273.15
        System.out.println(Sensor.isPhysical(-300));    // false
        // Sensor.ABSOLUTE_ZERO = 0;             // error: cannot assign a value
                                                 //        to static final variable
        // new Sensor();                         // error: Sensor is abstract;
                                                 //        cannot be instantiated
        // Sensor.round(1.0);                    // error: round(double) has private
                                                 //        access in Sensor
        try {
            new Thermometer(-300);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());         // below absolute zero
        }
    }
}
