package org.example.patterns.state;

public class CreatedState implements OrderState {
    @Override
    public void next(Order order) {
        order.setState(new PaidState());
    }

    @Override
    public String name() {
        return "CREATED";
    }
}