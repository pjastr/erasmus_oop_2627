package w7.composition.pricing;

public class ThresholdDiscount implements DiscountPolicy {
    private final double threshold;
    private final double amount;

    public ThresholdDiscount(double threshold, double amount) {
        this.threshold = threshold;
        this.amount = amount;
    }

    @Override
    public double apply(double total) {
        return total >= threshold ? total - amount : total;
    }
}
