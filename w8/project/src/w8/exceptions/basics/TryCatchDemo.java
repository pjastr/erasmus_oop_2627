package w8.exceptions.basics;

public class TryCatchDemo {
    static int parseOrDefault(String text, int defaultValue) {
        try {
            int value = Integer.parseInt(text.trim());
            System.out.println("  parsed " + value);     // skipped after an exception
            return value;
        } catch (NumberFormatException e) {
            System.out.println("  bad number: " + e.getMessage());
            return defaultValue;
        }
    }

    public static void main(String[] args) {
        int sum = 0;
        for (String s : new String[] {"42", " 7 ", "x1"}) {
            sum += parseOrDefault(s, 0);
        }
        System.out.println("sum = " + sum);              // sum = 49
        // parseOrDefault(null, 0);   // NullPointerException: not caught here,
    }                                 // goes up to the caller
}
