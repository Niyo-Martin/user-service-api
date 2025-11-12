package com.example.user_service_api.repository;

import com.example.user_service_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository; // 1. Import this
import org.springframework.stereotype.Repository; // 2. Import this

import java.util.Optional;

/**
 * 3. @Repository
 * This annotation tells Spring that this interface is a
 * "Repository" bean and should be managed by the Spring container.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    // 4. JpaRepository<User, Integer>
    //    We pass it two "generic" types:
    //    a) The Entity type it manages: User
    //    b) The type of the Primary Key: Integer (because our 'id' field is int)

    /**
     * 5. This is the "magic" query method.
     * Because this method is named 'findByUsername', Spring Data JPA
     * will automatically implement it and generate the SQL:
     * "SELECT * FROM users WHERE username = ?"
     *
     * @param username The username to search for.
     * @return An Optional<User> containing the user if found, or empty if not.
     */
    Optional<User> findByUsername(String username);

    // That's it! You don't write any other code in this file.
    // Spring gives you .save(), .findById(), .findAll(), .delete(), etc.
    // all for free from JpaRepository.
}