package org.example.entities;

public class Credentials {
    private final String email;
    private String password;

    public Credentials() {
        this.email = "";
        this.password = "";
    }

    public Credentials(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

}

