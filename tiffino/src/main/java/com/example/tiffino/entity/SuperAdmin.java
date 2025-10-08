package com.example.tiffino.entity;

import jakarta.persistence.*;
import lombok.Data; // Lombok for boilerplate code

@Entity
@Table(name = "superadmin")
@Data // Generates Getters, Setters, toString, etc.
public class SuperAdmin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Use IDENTITY for auto-increment
    @Column(name = "super_admin_id")
    private Long superAdminId;

    @Column(name = "admin_name")
    private String adminName;

    @Column(name = "email", unique = true, nullable = false)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role = Role.SUPER_ADMIN;

    // Implement UserDetails interface or create a separate User model for Spring Security
    // For simplicity, we'll map this entity directly to security context logic later.
}
