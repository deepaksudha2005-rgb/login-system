package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testSuccessfulLogin() {
        App system = new App();
        system.register("user", "pass");
        assertTrue(system.login("user", "pass"));
    }

    @Test
    public void testFailedLogin() {
        App system = new App();
        system.register("user", "pass");
        assertFalse(system.login("user", "wrong"));
    }

    @Test
    public void testDuplicateRegistration() {
        App system = new App();
        assertTrue(system.register("newuser", "pass"));
        assertFalse(system.register("newuser", "otherpass"));
    }
}
