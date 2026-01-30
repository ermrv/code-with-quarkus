package org.acme.models;

public class GreetingDTO {
    private String message;

    public GreetingDTO() {
    }

    public GreetingDTO(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
