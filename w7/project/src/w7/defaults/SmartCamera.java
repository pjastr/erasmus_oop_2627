package w7.defaults;

public interface SmartCamera extends Camera {
    @Override
    default String describe() {                  // more specific than Camera
        return "smart camera";
    }
}
