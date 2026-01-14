package org.example.patterns.state;

public class StateDemo {
    public static void run() {
        System.out.println("---- State Pattern ----");

        Order order = new Order();
        order.printStatus();

        order.next();
        order.printStatus();

        order.next();
        order.printStatus();

        order.next();
        order.printStatus();

        System.out.println();
    }
}
