package org.example.patterns.chain;

public class AuthHandler extends Handler {
    @Override
    protected String process(Request request) {
        if (request.getToken() == null || request.getToken().isBlank()) {
            return "REJECTED: Missing token";
        }
        return null;
    }
}