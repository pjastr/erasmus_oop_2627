package w10_11.lambdas.strategy;

import java.util.Objects;

public final class Checkout {                    // lecture 7: unchanged
    private DiscountPolicy policy;

    public Checkout(DiscountPolicy policy) {
        setPolicy(policy);
    }

    public void setPolicy(DiscountPolicy policy) {
        this.policy = Objects.requireNonNull(policy);
    }

    public double total(double... prices) {
        double sum = 0;
        for (double p : prices) {
            sum += p;
        }
        return policy.apply(sum);
    }
}
