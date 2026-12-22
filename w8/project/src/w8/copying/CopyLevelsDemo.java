package w8.copying;

public class CopyLevelsDemo {
    public static void main(String[] args) {
        Polyline original = new Polyline("route", new Point(0, 0), new Point(1, 1));
        Polyline shallow = original.shallowCopy();
        Polyline array = original.arrayCopy();
        Polyline deep = original.clone();
        Polyline constructed = new Polyline(original);

        original.rename("changed");              // new String in the original's field
        original.get(0).move(10, 10);            // change a shared point
        original.set(1, new Point(5, 5));        // change the original's array

        System.out.println("original:    " + original);      // changed[(10, 10), (5, 5)]
        System.out.println("shallow:     " + shallow);       // route[(10, 10), (5, 5)]
        System.out.println("array:       " + array);         // route[(10, 10), (1, 1)]
        System.out.println("deep:        " + deep);          // route[(0, 0), (1, 1)]
        System.out.println("constructor: " + constructed);   // route[(0, 0), (1, 1)]

        System.out.println(deep != original);                // true
        System.out.println(deep.getClass() == original.getClass());   // true
    }
}
