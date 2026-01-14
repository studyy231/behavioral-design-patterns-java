package org.example.patterns.state;

public class ShippedState implements OrderState {
    @Override
    public void next(Order order) {
        order.setState(new DeliveredState());
    }

    @Override
    public String name() {
        return "SHIPPED";
    }
}
