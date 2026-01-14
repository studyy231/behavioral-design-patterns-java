package org.example.patterns.strategy;

public class StrategyDemo {
    public static void run() {
        System.out.println("---- Strategy Pattern ----");

        Checkout checkout = new Checkout();

        checkout.setPaymentStrategy(new CardPayment("4111-1111-1111-1111"));
        checkout.pay(100);

        checkout.setPaymentStrategy(new CashPayment());
        checkout.pay(50);

        System.out.println();
    }
}
