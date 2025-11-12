package com.example.user_service_api.service;

import com.example.user_service_api.model.User;
import org.springframework.stereotype.Service; // 1. Import the annotation

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 2. @Service
 * This tells Spring: "Create ONE instance of this class (a 'singleton')
 * and keep it in your 'application context'. If anyone else
 * asks for a 'UserService', inject this one."
 */
@Service
public class UserService {

    // Our in-memory "database"
    private final Map<String, User> users = new HashMap<>();

    // We'll pre-load some data for testing
    public UserService() {
        users.put("alice", new User(1, 30, true, "alice", "alice@example.com"));
        users.put("bob", new User(2, 25, false, "bob", "bob@example.com"));
    }

    // (Note: We're skipping the 'throw exception' for now to keep it simple)

    public void addUser(User user) {
        if (user != null && user.getUsername() != null) {
            users.put(user.getUsername(), user);
        }
    }

    public Optional<User> findUserByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
    // Inside UserService.java

    public Optional<User> updateUser(String username, User updatedUser) {
        // Check if the user exists
        if (!users.containsKey(username)) {
            return Optional.empty(); // Not found
        }

        // We found the user.
        // In a real app, we'd update fields. Here, we'll just replace the
        // object, but we MUST ensure the username (our key) isn't changed
        // or that we update the key.

        // Simple replacement:
        updatedUser.setUsername(username); // Ensure the key is consistent
        users.put(username, updatedUser);
        return Optional.of(updatedUser);
    }

    public boolean deleteUser(String username) {
        // .remove() returns the object that was removed, or null if not found
        if (users.remove(username) != null) {
            return true; // Deletion was successful
        }
        return false; // User not found
    }
}