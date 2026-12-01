package com.example.bivoca.data.model;

public class LoginRequest {

    private final String email;
    private final String username;
    private final String password;

    public LoginRequest(String email, String password) {
        this(email, null, password);
    }

    private LoginRequest(String email, String username, String password) {
        this.email = email;
        this.username = username;
        this.password = password;
    }

    public static LoginRequest forUsername(String username, String password) {
        return new LoginRequest(null, username, password);
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
