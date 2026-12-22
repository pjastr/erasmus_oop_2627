package w7.multiple;

public class Penguin extends Animal implements Swimmer {       // cannot fly
    public Penguin(String name) {
        super(name);
    }

    @Override
    public String sound() {
        return "squawk";
    }

    @Override
    public String swim() {
        return getName() + " dives deep";
    }
}
