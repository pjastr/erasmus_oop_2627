package w7.multiple.conflicts;

public class Seaplane implements Plane, Boat {
    @Override
    public int speed() {                         // ONE method fulfils both
        return 300;                              // contracts: 300 km/h on water?
    }

    public String limits() {
        // return "limit: " + LIMIT;             // error: reference to LIMIT is
                                                 // ambiguous: both variable LIMIT in
                                                 // Plane and variable LIMIT in Boat match
        return Plane.LIMIT + " m, " + Boat.LIMIT + " passengers";
    }
}
