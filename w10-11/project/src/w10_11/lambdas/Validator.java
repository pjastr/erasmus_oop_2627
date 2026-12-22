package w10_11.lambdas;

@FunctionalInterface                             // lecture 7: our own functional interface
public interface Validator {
    boolean isValid(String text);

    default Validator and(Validator other) {     // returns a NEW lambda
        return text -> isValid(text) && other.isValid(text);
    }

    default Validator negate() {
        return text -> !isValid(text);
    }

    static Validator maxLength(int n) {          // a factory of validators
        return text -> text.length() <= n;
    }
}
