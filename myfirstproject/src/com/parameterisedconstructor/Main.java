package com.parameterisedconstructor;

class User {
    String name;
    String membership;

    // Guest User (default)
    User() {
        System.out.println("Guest User Created");
    }

    // Registered User
    User(String name) {
        this(); // calls Guest constructor
        this.name = name;
        System.out.println("Registered User: " + name);
    }

    // Premium User
    User(String name, String membership) {
        this(name); // calls Registered constructor
        this.membership = membership;
        System.out.println("Premium User Membership: " + membership);
    }
}

public class Main {
    public static void main(String[] args) {
        User u1 = new User(); // Guest
        System.out.println();

        User u2 = new User("Rahul"); // Registered
        System.out.println();

        User u3 = new User("Rahul", "Gold"); // Premium
    }
}