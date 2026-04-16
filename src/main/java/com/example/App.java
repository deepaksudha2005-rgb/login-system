package com.example;

import java.util.HashMap;
import java.util.Map;

public class App {
    private static final Map<String, String> users = new HashMap<>();

    public static void main(String[] args) {
        App system = new App();
        system.register("user1", "pass1");
        boolean loggedIn = system.login("user1", "pass1");
        System.out.println("Login status for user1: " + loggedIn);
    }

    public boolean register(String username, String password) {
        if (users.containsKey(username)) {
            return false;
        }
        users.put(username, password);
        return true;
    }

    public boolean login(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }
}
