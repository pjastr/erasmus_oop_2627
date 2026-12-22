package w10_11.lambdas.strategy;

import java.util.List;

public class StrategyDemo {
    static DiscountPolicy percent(int p) {       // a factory instead of a class
        return total -> total * (100 - p) / 100;
    }

    public static void main(String[] args) {
        Checkout checkout = new Checkout(total -> total);          // NoDiscount
        System.out.println(checkout.total(50, 80));                // 130.0

        checkout.setPolicy(percent(10));                           // PercentDiscount(10)
        System.out.println(checkout.total(50, 80));                // 117.0

        checkout.setPolicy(t -> t >= 100 ? t - 15 : t);            // ThresholdDiscount
        System.out.println(checkout.total(50, 80));                // 115.0

        Notifier console = (to, msg) -> System.out.println(to + ": " + msg);
        console.sendAll(List.of("anna", "jan"), "exam at 10:00");  // default method
        Notifier logged = (to, msg) -> {                           // a decorator as a lambda
            System.out.println("[log] " + to);
            console.send(to, msg);
        };
        logged.send("ewa", "room 101");
    }
}
