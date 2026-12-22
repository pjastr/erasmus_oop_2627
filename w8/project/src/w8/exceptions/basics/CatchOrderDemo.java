package w8.exceptions.basics;

public class CatchOrderDemo {
    static String describe(String[] data, int i) {
        try {
            int value = Integer.parseInt(data[i]);
            return "100 / " + value + " = " + (100 / value);
        } catch (NumberFormatException e) {          // the most specific first
            return "not a number";
        } catch (ArithmeticException e) {
            return "division by zero";
        } catch (RuntimeException e) {               // the most general last
            return "other: " + e.getClass().getSimpleName();
        }
    }
    // } catch (RuntimeException e) { ...
    // } catch (NumberFormatException e) {   // error: exception NumberFormatException
    //                                       //        has already been caught

    public static void main(String[] args) {
        String[] data = {"4", "zero", "0"};
        for (int i = 0; i <= data.length; i++) {
            System.out.println(describe(data, i));
        }
    }
}
