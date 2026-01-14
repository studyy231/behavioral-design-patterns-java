package org.example.patterns.mediator;

public class User {
    private final String name;
    private final Mediator mediator;

    public User(String name, Mediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    public void send(String message) {
        System.out.println(name + " sends: " + message);
        mediator.send(message, this);
    }

    public void receive(String message, String from) {
        System.out.println(name + " receives from " + from + ": " + message);
    }
}
