package org.example.patterns.state;

public class DeliveredState implements OrderState {
    @Override
    public void next(Order order) {
        System.out.println("Order already delivered. No next state.");
    }

    @Override
    public String name() {
        return "DELIVERED";
    }
}