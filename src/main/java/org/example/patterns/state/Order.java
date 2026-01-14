package org.example.patterns.state;

public class Order {
    private OrderState state = new CreatedState();

    public void setState(OrderState state) {
        this.state = state;
    }

    public void next() {
        state.next(this);
    }

    public void printStatus() {
        System.out.println("Order state: " + state.name());
    }
}