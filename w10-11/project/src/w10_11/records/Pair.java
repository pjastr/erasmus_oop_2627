package w10_11.records;

public record Pair<A, B>(A first, B second) {    // lecture 9: 40 lines, now 1
    public static <A, B> Pair<A, B> of(A first, B second) {
        return new Pair<>(first, second);
    }

    public Pair<B, A> swap() {
        return new Pair<>(second, first);
    }
}
