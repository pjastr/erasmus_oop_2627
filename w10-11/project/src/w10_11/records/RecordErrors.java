package w10_11.records;

// Each commented-out declaration is a compile error (see the slides).
public class RecordErrors {
    // record Point3(int x, int y, int z) extends Point { }
    //   error: '{' expected                     (records cannot extend classes)

    // record Counter(int start) {
    //     private int current;                  // error: field declaration must be static
    // }                                         //   (consider replacing field with record component)

    // record Box(int size) {
    //     void grow() { size++; }               // error: cannot assign a value
    // }                                         //        to final variable size

    // record Pixel(int x, int y) {
    //     Pixel(int x) { }                      // error: constructor is not canonical, so it
    // }                                         //   must invoke another constructor of class Pixel

    // class Point3 extends Point { }            // error: cannot inherit from final Point

    record Celsius(double degrees) {             // allowed: static fields and methods
        static final double ABSOLUTE_ZERO = -273.15;

        static Celsius freezing() {
            return new Celsius(0);
        }
    }

    public static void main(String[] args) {
        System.out.println(Celsius.freezing() + " " + Celsius.ABSOLUTE_ZERO);
        System.out.println(Point.class.getSuperclass().getName());   // java.lang.Record
    }
}
