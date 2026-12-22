package w7.defaults;

public class DefaultRulesDemo {
    public static void main(String[] args) {
        Camera[] cameras = {
            new SmartPhone(), new Tablet(), new ActionCam(), new FilmCamera()
        };
        for (Camera c : cameras) {
            System.out.println(c.getClass().getSimpleName() + " -> " + c.describe());
        }
    }
}
