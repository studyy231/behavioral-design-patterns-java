package org.example.patterns.observer;

public class ObserverDemo {
    public static void run() {
        System.out.println("---- Observer Pattern ----");

        WeatherStation station = new WeatherStation();
        station.addObserver(new PhoneDisplay("Alice"));
        station.addObserver(new PhoneDisplay("Bob"));

        station.setTemperature(22);
        station.setTemperature(27);

        System.out.println();
    }
}
