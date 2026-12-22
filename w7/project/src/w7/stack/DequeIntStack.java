package w7.stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeIntStack implements IntStack {
    private final Deque<Integer> items = new ArrayDeque<>();   // composition

    @Override
    public void push(int value) {
        items.push(value);                       // delegation
    }

    @Override
    public int pop() {
        checkNotEmpty();
        return items.pop();
    }

    @Override
    public int peek() {
        checkNotEmpty();
        return items.peek();
    }

    @Override
    public int size() {
        return items.size();
    }

    private void checkNotEmpty() {               // the same contract as
        if (items.isEmpty()) {                   // ArrayIntStack: the same
            throw new IllegalStateException("stack is empty");   // exception
        }
    }

    @Override
    public String toString() {                   // bottom -> top
        return items.reversed().toString();
    }
}
