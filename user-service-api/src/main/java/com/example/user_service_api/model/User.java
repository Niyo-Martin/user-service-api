package com.example.user_service_api.model;

// 1. Import all the new JPA (Jakarta Persistence API) annotations
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 2. @Entity
 * This tells JPA that this class is a "database entity" and
 * should be mapped to a database table.
 *
 * 3. @Table(name = "users")
 * (Optional) This explicitly tells JPA to name the table "users".
 * If you omit this, it will just use the class name "user".
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    /**
     * 4. @Id
     * This marks the 'id' field as the PRIMARY KEY.
     * Every table MUST have one.
     *
     * 5. @GeneratedValue(strategy = GenerationType.IDENTITY)
     * This tells JPA that the database should manage this field.
     * GenerationType.IDENTITY is the "auto-increment" strategy.
     * The DB will handle setting the ID (1, 2, 3...) when
     * a new user is created.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // We don't need special annotations for these!
    // JPA will automatically map them to columns
    // named "age", "verified", "username", and "email".
    private int age;
    private boolean verified;
    private String username;
    private String email;
}