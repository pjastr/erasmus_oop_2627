package w7.multiple.conflicts;

public class ConflictDemo {
    interface Counter {
        int count();
    }

    interface BigCounter {
        long count();
    }

    // interface Both extends Counter, BigCounter { }
    // error: types BigCounter and Counter are incompatible;
    //   both define count(), but with unrelated return types

    // class Both implements Counter, BigCounter {   // error: count() in Both
    //     public int count() { return 0; }          // cannot implement count() in
    // }                                             // BigCounter; return type int
                                                     // is not compatible with long
    public static void main(String[] args) {
        Seaplane s = new Seaplane();
        Plane p = s;
        Boat b = s;
        System.out.println(p.speed() + " " + b.speed());   // 300 300
        System.out.println(s.limits());          // 12000 m, 50 passengers
    }
}
