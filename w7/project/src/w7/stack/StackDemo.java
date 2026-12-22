package w7.stack;

import java.util.Arrays;

public class StackDemo {
    static int[] reversed(int[] values, IntStack stack) {   // any implementation
        for (int v : values) {
            stack.push(v);
        }
        int[] result = new int[values.length];
        for (int i = 0; !stack.isEmpty(); i++) {
            result[i] = stack.pop();
        }
        return result;
    }

    static String checkContract(IntStack s) {     // the same test for every class
        s.push(1);
        s.push(2);
        if (s.peek() != 2 || s.size() != 2) return "push/peek broken";
        if (s.pop() != 2 || s.pop() != 1 || !s.isEmpty()) return "LIFO broken";
        try {
            s.pop();
            return "pop() on an empty stack did not throw";
        } catch (IllegalStateException expected) {
            return "contract OK";
        }
    }

    public static void main(String[] args) {
        IntStack[] stacks = {new ArrayIntStack(), new DequeIntStack()};
        for (IntStack s : stacks) {
            String name = s.getClass().getSimpleName();
            System.out.println(name + ": " + checkContract(s) + ", "
                    + Arrays.toString(reversed(new int[] {1, 2, 3}, s)));
        }

        IntStack s = IntStack.of(1, 2, 3);       // static method of the interface
        s.pushAll(4, 5);                         // ArrayIntStack.pushAll()
        System.out.println(s + " top = " + s.peek());
        // ArrayIntStack.of(1, 2);               // error: cannot find symbol
        // s.of(1, 2);                           // error: illegal static interface
                                                 //        method call
    }
}
