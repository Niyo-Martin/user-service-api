package com.example.user_service_api.config;

import com.example.user_service_api.model.User;
import com.example.user_service_api.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserService userService;

    public DataInitializer(UserService userService) {
        this.userService = userService;
    }

    /**
     * This method now contains a "gatekeeper" check.
     * It checks if the database is empty BEFORE adding data.
     * This prevents duplicate users from being created every
     * time you restart your application.
     */
    @Override
    public void run(String... args) throws Exception {

        // 1. Check if the database is empty by calling the service
        if (userService.getAllUsers().isEmpty()) {

            // 2. If it's empty, print a message and add the test data.
            System.out.println("----- EMPTY DATABASE, INITIALIZING TEST DATA -----");

            User alice = new User(0, 30, true, "alice", "alice@example.com");
            User bob = new User(0, 25, false, "bob", "bob@example.com");

            userService.addUser(alice);
            userService.addUser(bob);

            System.out.println("----- TEST DATA INITIALIZED -----");
        } else {

            // 3. If it's NOT empty, skip initialization.
            System.out.println("----- DATABASE ALREADY CONTAINS DATA, SKIPPING INITIALIZATION -----");
        }
    }
}