package w9.stack;

public class StackDemo {
    static <T> void moveAll(Stack<T> from, Stack<T> to) {   // generic method
        while (!from.isEmpty()) {
            to.push(from.pop());
        }
    }

    public static void main(String[] args) {
        Stack<String> words = new ArrayStack<>();
        words.push("generic");
        words.push("types");
        String top = words.pop();                // String: no cast
        System.out.println(top + " " + words.size());   // types 1
        // words.push(42);                       // error: incompatible types:
                                                 //        int cannot be converted to String
        Stack<Integer> numbers = Stack.of(1, 2, 3);   // T = Integer
        Stack<Integer> reversed = new ArrayStack<>();
        moveAll(numbers, reversed);
        System.out.println(reversed);            // [3, 2, 1]  (bottom -> top)

        for (int n : reversed) {                 // Iterable: top -> bottom
            System.out.print(n + " ");           // 1 2 3
        }
        System.out.println();
    }
}
