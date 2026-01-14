package org.example.patterns.iterator;

public class IteratorDemo {
    public static void run() {
        System.out.println("---- Iterator Pattern ----");

        NameCollection names = new NameCollection();
        names.add("Ana");
        names.add("Bogdan");
        names.add("Carmen");

        for (String n : names) {
            System.out.println("Name: " + n);
        }

        System.out.println();
    }
}
