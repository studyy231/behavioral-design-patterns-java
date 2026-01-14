package org.example.patterns.chain;

public class Request {
    private final String token;
    private final int requestsPerMinute;
    private final String action;

    public Request(String token, int requestsPerMinute, String action) {
        this.token = token;
        this.requestsPerMinute = requestsPerMinute;
        this.action = action;
    }

    public String getToken() {
        return token;
    }

    public int getRequestsPerMinute() {
        return requestsPerMinute;
    }

    public String getAction() {
        return action;
    }
}