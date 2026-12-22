package w8.exceptions.basics;

public class StackTraceDemo {
    static int parseAge(String text) {
        return Integer.parseInt(text);           // may throw NumberFormatException
    }

    static int readAge(String[] record) {
        return parseAge(record[1]);
    }

    public static void main(String[] args) {
        System.out.println(readAge(new String[] {"Anna", "21"}));   // 21
        System.out.println(readAge(new String[] {"Jan", "abc"}));   // exception
        System.out.println("never printed");
    }
}
