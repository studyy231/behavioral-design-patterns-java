package org.example.patterns.chain;

public abstract class Handler {
    private Handler next;

    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    public String handle(Request request) {
        String result = process(request);
        if (result != null) {
            return result; // stop chain
        }
        if (next == null) {
            return "OK (end of chain)";
        }
        return next.handle(request);
    }

    protected abstract String process(Request request);
}
