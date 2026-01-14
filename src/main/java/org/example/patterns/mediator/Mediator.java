package org.example.patterns.mediator;

public interface Mediator {
    void send(String message, User from);
    void register(User user);
}
