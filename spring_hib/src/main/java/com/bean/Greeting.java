package com.bean;

public class Greeting {

    private int id;
    private String message;

    // No-argument constructor
    public Greeting() {
    }

    // Parameterized constructor
    public Greeting(int id, String message) {
        this.id = id;
        this.message = message;
    }

    // Getter & Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
