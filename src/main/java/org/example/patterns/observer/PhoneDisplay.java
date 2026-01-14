package org.example.patterns.observer;

public class PhoneDisplay implements Observer {
    private final String owner;

    public PhoneDisplay(String owner) {
        this.owner = owner;
    }

    @Override
    public void update(int temperature) {
        System.out.println("PhoneDisplay(" + owner + ") -> temperature is now " + temperature + "°C");
    }
}
