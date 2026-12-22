package w7.multiple;

public class Drone implements Flyer {                          // not an Animal
    private final String model;

    public Drone(String model) {
        this.model = model;
    }

    @Override
    public String fly() {
        return "drone " + model + " hovers";
    }
}
