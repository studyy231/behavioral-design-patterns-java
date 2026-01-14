package org.example.patterns.mediator;

public class MediatorDemo {
    public static void run() {
        System.out.println("---- Mediator Pattern ----");

        ChatRoom mediator = new ChatRoom();
        User alice = new User("Alice", mediator);
        User bob = new User("Bob", mediator);

        mediator.register(alice);
        mediator.register(bob);

        alice.send("Hello Bob!");
        bob.send("Hello Alice!");

        System.out.println();
    }
}
