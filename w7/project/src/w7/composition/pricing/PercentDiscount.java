package w7.composition.pricing;

public class PercentDiscount implements DiscountPolicy {
    private final int percent;

    public PercentDiscount(int percent) {
        this.percent = percent;
    }

    @Override
    public double apply(double total) {
        return total * (100 - percent) / 100;
    }
}
