package org.example.patterns.state;

public class PaidState implements OrderState {
    @Override
    public void next(Order order) {
        order.setState(new ShippedState());
    }

    @Override
    public String name() {
        return "PAID";
    }
}
