package w8.exceptions.basics;

public class FinallyDemo {
    static int divide(int a, int b) {
        try {
            System.out.println("  try");
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("  catch: " + e.getMessage());
            return 0;
        } finally {
            System.out.println("  finally");     // always, even after return
        }
    }

    static void failing() {
        try {
            throw new IllegalStateException("boom");
        } finally {
            System.out.println("  finally before the exception leaves");
        }
    }

    public static void main(String[] args) {
        System.out.println("result " + divide(10, 2));
        System.out.println("result " + divide(1, 0));
        try {
            failing();
        } catch (IllegalStateException e) {
            System.out.println("caught: " + e.getMessage());
        }
    }
}
