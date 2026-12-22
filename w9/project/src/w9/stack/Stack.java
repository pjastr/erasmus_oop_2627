package w9.stack;

/**
 * A LIFO stack of values of type T (lecture 7: IntStack, now generic).
 * Not java.util.Stack.
 */
public interface Stack<T> extends Iterable<T> {  // for-each: from top to bottom
    void push(T value);

    /** @throws IllegalStateException if the stack is empty */
    T pop();

    /** @throws IllegalStateException if the stack is empty */
    T peek();

    int size();

    default boolean isEmpty() {
        return size() == 0;
    }

    @SafeVarargs                                 // generic varargs: see the slides
    static <T> Stack<T> of(T... values) {        // generic static factory
        Stack<T> stack = new ArrayStack<>();
        for (T v : values) {
            stack.push(v);
        }
        return stack;
    }
}
