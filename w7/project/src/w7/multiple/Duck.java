package w7.multiple;

public class Duck extends Animal implements Flyer, Swimmer {   // 1 class + 2 roles
    public Duck(String name) {
        super(name);
    }

    @Override
    public String sound() {                      // from Animal
        return "quack";
    }

    @Override
    public String fly() {                        // from Flyer
        return getName() + " flies low over the lake";
    }

    @Override
    public String swim() {                       // from Swimmer
        return getName() + " paddles";
    }
}
