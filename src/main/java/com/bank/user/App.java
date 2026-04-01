package com.bank.user;

import java.util.*;

class User {
    String name;
    double balance;

    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
}

public class App {
    public static void main(String[] args) {

        List<User> users = new ArrayList<>();

        users.add(new User("Mootaz", 1000));
        users.add(new User("Ali", 500));

        users.get(0).balance += 200;
        users.get(1).balance -= 100;

        System.out.println("=== BANKING SERVICE STARTED ===");

        for (User u : users) {
            System.out.println("User: " + u.name + " | Balance: " + u.balance);
        }

        System.out.println("=== END ===");
    }
}