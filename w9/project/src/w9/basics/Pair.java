package w9.basics;

import java.util.Objects;

public final class Pair<A, B> {                  // two type parameters
    private final A first;
    private final B second;

    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    public static <A, B> Pair<A, B> of(A first, B second) {   // generic factory
        return new Pair<>(first, second);
    }

    public A getFirst() { return first; }
    public B getSecond() { return second; }

    public Pair<B, A> swap() {                   // uses the class parameters
        return new Pair<>(second, first);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Pair<?, ?> p             // Pair<A, B> is not allowed here
                && Objects.equals(first, p.first) && Objects.equals(second, p.second);
    }

    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}
