package org.example.patterns.strategy;

public class Checkout {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void pay(int amount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("PaymentStrategy not set!");
        }
        paymentStrategy.pay(amount);
    }
}
