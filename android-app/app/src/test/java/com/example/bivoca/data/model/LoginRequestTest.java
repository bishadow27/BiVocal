package com.example.bivoca.data.model;

import com.google.gson.Gson;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class LoginRequestTest {
    private final Gson gson = new Gson();

    @Test public void usernameLoginSendsUsernameAndPasswordOnly() {
        assertEquals("{\"username\":\"Existing\",\"password\":\"password8\"}",
                gson.toJson(LoginRequest.forUsername("Existing", "password8")));
    }

    @Test public void legacyEmailLoginStillSendsEmailAndPasswordOnly() {
        assertEquals("{\"email\":\"existing@example.com\",\"password\":\"password8\"}",
                gson.toJson(new LoginRequest("existing@example.com", "password8")));
    }
}
