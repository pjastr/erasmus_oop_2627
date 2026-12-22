package w8.copying;

class Sheep {                                    // NOT Cloneable
    private final String name;

    Sheep(String name) {
        this.name = name;
    }

    @Override
    public Sheep clone() throws CloneNotSupportedException {
        return (Sheep) super.clone();            // Object.clone() checks the marker
    }

    @Override
    public String toString() {
        return name;
    }
}

public class CloneRulesDemo {
    public static void main(String[] args) {
        Object o = new Point(1, 2);
        // Object copy = o.clone();              // error: clone() has protected access
                                                 //        in Object
        Point p = ((Point) o).clone();           // public in Point: OK, no cast
        System.out.println(p);                   // (1, 2)

        try {
            new Sheep("Dolly").clone();
        } catch (CloneNotSupportedException e) {
            System.out.println("not cloneable: " + e.getMessage());   // w8.copying.Sheep
        }

        int[] numbers = {1, 2, 3};
        int[] copy = numbers.clone();            // arrays: public clone(), no cast
        copy[0] = 100;
        System.out.println(numbers[0] + " " + copy[0]);   // 1 100
    }
}
