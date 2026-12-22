package w7.stack;

import java.util.Arrays;

public class ArrayIntStack implements IntStack {
    private int[] data = new int[4];
    private int size;

    @Override
    public void push(int value) {
        if (size == data.length) {
            data = Arrays.copyOf(data, 2 * data.length);
        }
        data[size++] = value;
    }

    @Override
    public int pop() {
        int top = peek();                        // checks the precondition
        size--;
        return top;
    }

    @Override
    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("stack is empty");
        }
        return data[size - 1];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void pushAll(int... values) {         // overrides the default:
        int needed = size + values.length;       // at most one copy of the array
        if (needed > data.length) {
            data = Arrays.copyOf(data, Math.max(needed, 2 * data.length));
        }
        System.arraycopy(values, 0, data, size, values.length);
        size = needed;
    }

    @Override
    public String toString() {                   // bottom -> top
        return Arrays.toString(Arrays.copyOf(data, size));
    }
}
