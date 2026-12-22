package w8.exceptions.basics;

public class MultiCatchDemo {
    static int secondNumber(String csv) {
        try {
            return Integer.parseInt(csv.split(",")[1].trim());
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {   // Java 7
            System.out.println("  invalid '" + csv + "': " + e.getClass().getSimpleName());
            return 0;
        }
    }
    // catch (NumberFormatException | IllegalArgumentException e)
    // error: Alternatives in a multi-catch statement cannot be related by subclassing

    public static void main(String[] args) {
        System.out.println(secondNumber("1, 2, 3"));     // 2
        System.out.println(secondNumber("1, two"));      // NumberFormatException -> 0
        System.out.println(secondNumber("1"));           // ArrayIndexOutOfBounds... -> 0
    }
}
