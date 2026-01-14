package org.example.patterns.command;

public class Light {
    private final String location;

    public Light(String location) {
        this.location = location;
    }

    public void turnOn() {
        System.out.println(location + " light: ON");
    }

    public void turnOff() {
        System.out.println(location + " light: OFF");
    }
}