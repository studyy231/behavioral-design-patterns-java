package org.example.patterns.chain;

public class BusinessLogicHandler extends Handler {
    @Override
    protected String process(Request request) {
        return "OK: Action executed -> " + request.getAction();
    }
}