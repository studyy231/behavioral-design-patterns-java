package org.example.patterns.state;

public interface OrderState {
    void next(Order order);
    String name();
}