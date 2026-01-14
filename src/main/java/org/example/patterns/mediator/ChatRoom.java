package org.example.patterns.mediator;

import java.util.ArrayList;
import java.util.List;

public class ChatRoom implements Mediator {
    private final List<User> users = new ArrayList<>();

    @Override
    public void register(User user) {
        users.add(user);
    }

    @Override
    public void send(String message, User from) {
        for (User u : users) {
            if (u != from) {
                u.receive(message, from.getName());
            }
        }
    }
}
