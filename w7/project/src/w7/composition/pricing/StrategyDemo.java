package w7.composition.pricing;

public class StrategyDemo {
    public static void main(String[] args) {
        Checkout checkout = new Checkout(new NoDiscount());
        System.out.println(checkout.total(50, 80));   // 130.0

        checkout.setPolicy(new PercentDiscount(10));  // the same object,
        System.out.println(checkout.total(50, 80));   // 117.0  new behaviour

        checkout.setPolicy(new ThresholdDiscount(100, 15));
        System.out.println(checkout.total(50, 80));   // 115.0
        System.out.println(checkout.total(50, 40));   // 90.0
    }
}
