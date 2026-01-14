package org.example;

import org.example.patterns.chain.ChainDemo;
import org.example.patterns.command.CommandDemo;
import org.example.patterns.iterator.IteratorDemo;
import org.example.patterns.mediator.MediatorDemo;
import org.example.patterns.observer.ObserverDemo;
import org.example.patterns.state.StateDemo;
import org.example.patterns.strategy.StrategyDemo;
import org.example.patterns.template.TemplateDemo;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Behavioral Design Patterns Demo ===\n");

        StrategyDemo.run();
        ObserverDemo.run();
        CommandDemo.run();
        StateDemo.run();
        ChainDemo.run();
        TemplateDemo.run();
        IteratorDemo.run();
        MediatorDemo.run();

        System.out.println("\n=== End ===");
    }
}
