package w7.composition.pricing;

public interface DiscountPolicy {
    double apply(double total);                  // returns the price to pay
}
