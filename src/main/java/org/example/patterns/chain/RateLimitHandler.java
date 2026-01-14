package org.example.patterns.chain;

public class RateLimitHandler extends Handler {
    @Override
    protected String process(Request request) {
        if (request.getRequestsPerMinute() > 100) {
            return "REJECTED: Rate limit exceeded";
        }
        return null;
    }
}