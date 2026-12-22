package w7.composition.pricing;

import java.util.Objects;

public final class Checkout {
    private DiscountPolicy policy;               // strategy: a field

    public Checkout(DiscountPolicy policy) {
        setPolicy(policy);
    }

    public void setPolicy(DiscountPolicy policy) {   // replaceable at runtime
        this.policy = Objects.requireNonNull(policy);
    }

    public double total(double... prices) {
        double sum = 0;
        for (double p : prices) {
            sum += p;
        }
        return policy.apply(sum);                // delegation
    }
}
