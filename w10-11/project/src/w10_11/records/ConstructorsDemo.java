package w10_11.records;

public class ConstructorsDemo {
    public static void main(String[] args) {
        Range r = new Range(2, 7);
        System.out.println(r + " " + r.length() + " " + r.contains(7));   // Range[from=2, to=7] 5 false
        System.out.println(new Range(4));                // Range[from=0, to=4]
        System.out.println(Range.of(10, 3));             // Range[from=10, to=13]

        Range longer = r.withTo(20);                     // r itself does not change
        System.out.println(r + " -> " + longer);         // Range[from=2, to=7] -> Range[from=2, to=20]

        Email e = new Email("  Anna.Nowak@Uni.EDU ");
        System.out.println(e.value());                   // anna.nowak@uni.edu
        System.out.println(e.equals(new Email("anna.nowak@uni.edu")));   // true

        try {
            new Range(5, 1);
        } catch (IllegalArgumentException ex) {
            System.out.println("invalid: " + ex.getMessage());           // invalid: 5 > 1
        }
    }
}
