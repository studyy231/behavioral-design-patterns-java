package org.example.patterns.command;

public class CommandDemo {
    public static void run() {
        System.out.println("---- Command Pattern ----");

        Light livingRoomLight = new Light("Living Room");
        Command on = new TurnOnCommand(livingRoomLight);
        Command off = new TurnOffCommand(livingRoomLight);

        RemoteControl remote = new RemoteControl();
        remote.setCommand(on);
        remote.pressButton();

        remote.setCommand(off);
        remote.pressButton();

        System.out.println();
    }
}
