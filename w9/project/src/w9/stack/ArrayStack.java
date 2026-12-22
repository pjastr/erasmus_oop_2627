package w9.stack;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayStack<T> implements Stack<T> {
    private Object[] data = new Object[4];       // new T[4] is not allowed
    private int size;

    @Override
    public void push(T value) {
        if (size == data.length) {
            data = Arrays.copyOf(data, 2 * data.length);
        }
        data[size++] = value;
    }

    @Override
    public T pop() {
        T top = peek();
        data[--size] = null;                     // let the GC collect the object
        return top;
    }

    @Override
    @SuppressWarnings("unchecked")               // safe: only T values are stored
    public T peek() {
        if (size == 0) {
            throw new IllegalStateException("stack is empty");
        }
        return (T) data[size - 1];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<T> iterator() {              // Iterable<T>: from top to bottom
        return new StackIterator();
    }

    private class StackIterator implements Iterator<T> {   // inner class: sees data
        private int next = size - 1;             // index of the next element

        @Override
        public boolean hasNext() {
            return next >= 0;
        }

        @Override
        @SuppressWarnings("unchecked")
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return (T) data[next--];
        }
    }

    @Override
    public String toString() {                   // bottom -> top
        return Arrays.toString(Arrays.copyOf(data, size));
    }
}
