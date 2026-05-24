package com.ex05.security;

public class UserContext {

    private static final ThreadLocal<String>
            username = new ThreadLocal<>();

    public static void set(String user) {
        username.set(user);
    }

    public static String getUsername() {
        return username.get();
    }

    public static void clear() {
        username.remove();
    }
}
