package w7.defaults;

public interface Camera {
    default String describe() {
        return "camera";
    }

    // default String toString() {               // error: default method toString
    //     return "camera";                      // in interface Camera overrides
    // }                                         // a member of java.lang.Object
}
