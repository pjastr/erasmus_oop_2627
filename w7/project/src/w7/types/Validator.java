package w7.types;

@FunctionalInterface                             // exactly one abstract method
public interface Validator {
    boolean isValid(String text);

    default String check(String text) {          // default methods are allowed
        return isValid(text) ? "OK" : "invalid: '" + text + "'";
    }
    // boolean isEmpty(String text);             // error: Unexpected
}                                                // @FunctionalInterface annotation
