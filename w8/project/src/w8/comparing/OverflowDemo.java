package w8.comparing;

public class OverflowDemo {
    static int badCompare(int a, int b) {        // popular, but wrong
        return a - b;
    }

    public static void main(String[] args) {
        int a = -2_000_000_000;
        int b = 2_000_000_000;
        System.out.println(badCompare(a, b));        // 294967296 (> 0: "a > b"!)
        System.out.println(Integer.compare(a, b));   // -1: correct
        System.out.println(Double.compare(0.1 + 0.2, 0.3));   // 1: 0.30000000000000004
    }
}
