package w7.stack;

/**
 * A LIFO stack of int values.
 * Contract: pop() and peek() refer to the most recently pushed value
 * that has not been popped yet.
 */
public interface IntStack {
    /** Puts the value on top. After the call: peek() == value, size() + 1. */
    void push(int value);

    /**
     * Removes and returns the top value.
     * @throws IllegalStateException if the stack is empty
     */
    int pop();

    /** Returns the top value. @throws IllegalStateException if empty */
    int peek();

    /** Number of values on the stack; never negative. */
    int size();

    default boolean isEmpty() {                  // built on abstract methods
        return size() == 0;
    }

    default void pushAll(int... values) {        // added later: no class breaks
        for (int v : values) {
            push(v);
        }
    }

    static IntStack of(int... values) {          // static factory method
        IntStack stack = new ArrayIntStack();
        stack.pushAll(values);
        return stack;
    }
}
