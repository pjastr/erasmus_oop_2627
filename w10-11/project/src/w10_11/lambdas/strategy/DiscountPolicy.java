package w10_11.lambdas.strategy;

@FunctionalInterface                             // lecture 7: one abstract method
public interface DiscountPolicy {
    double apply(double total);
}
