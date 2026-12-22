package w7.composition.pricing;

public class NoDiscount implements DiscountPolicy {
    @Override
    public double apply(double total) {
        return total;
    }
}
