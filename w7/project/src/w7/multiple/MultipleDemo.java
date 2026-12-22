package w7.multiple;

import java.util.List;

public class MultipleDemo {
    static void airShow(List<Flyer> flyers) {    // sees only fly()
        for (Flyer f : flyers) {
            System.out.println("  " + f.fly());
        }
    }

    static void swimmingRace(List<Swimmer> swimmers) {   // sees only swim()
        for (Swimmer s : swimmers) {
            System.out.println("  " + s.swim());
        }
    }

    public static void main(String[] args) {
        Duck duck = new Duck("Mallard");
        System.out.println("air show:");
        airShow(List.of(duck, new Drone("X1")));
        System.out.println("swimming race:");
        swimmingRace(List.of(duck, new Penguin("Emperor")));

        Flyer f = duck;                          // the same object,
        Swimmer s = duck;                        // three different views
        Animal a = duck;
        System.out.println(f == s && s == a);    // true
        System.out.println(a.sound());           // quack
        // f.swim();                             // error: cannot find symbol
    }
}
