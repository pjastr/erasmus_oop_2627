package w7.members;

public interface Sensor {
    double ABSOLUTE_ZERO = -273.15;              // public static final

    double read();                               // public abstract
    String unit();

    default String describe() {                  // public, with a body (Java 8)
        return round(read()) + " " + unit();
    }

    static boolean isPhysical(double celsius) {  // public static (Java 8)
        return celsius >= ABSOLUTE_ZERO;
    }

    private static double round(double value) {  // private helper (Java 9)
        return Math.round(value * 10) / 10.0;
    }

    // Not allowed in an interface:
    // private double last;                      // error: modifier private not allowed here
    // double offset;                            // error: = expected (constants only)
    // Sensor() { }                              // error: <identifier> expected
    // protected void calibrate();               // error: modifier protected not allowed here
    // final void reset();                       // error: modifier final not allowed here
}
