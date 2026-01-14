package org.example.patterns.chain;

public class ChainDemo {
    public static void run() {
        System.out.println("---- Chain of Responsibility ----");

        Handler auth = new AuthHandler();
        Handler rateLimit = new RateLimitHandler();
        Handler business = new BusinessLogicHandler();

        auth.setNext(rateLimit).setNext(business);

        Request ok = new Request("token123", 10, "createOrder");
        Request noToken = new Request("", 10, "createOrder");
        Request tooMany = new Request("token123", 1000, "createOrder");

        System.out.println("Request 1: " + auth.handle(ok));
        System.out.println("Request 2: " + auth.handle(noToken));
        System.out.println("Request 3: " + auth.handle(tooMany));

        System.out.println();
    }
}
