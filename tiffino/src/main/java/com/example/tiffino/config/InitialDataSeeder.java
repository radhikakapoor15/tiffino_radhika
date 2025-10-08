package com.example.tiffino.config;

import com.example.tiffino.entity.SuperAdmin;
import com.example.tiffino.repository.SuperAdminRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class InitialDataSeeder implements CommandLineRunner {

    private final SuperAdminRepository superAdminRepository;
    private final PasswordEncoder passwordEncoder;

    public InitialDataSeeder(SuperAdminRepository superAdminRepository, PasswordEncoder passwordEncoder) {
        this.superAdminRepository = superAdminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Check if a SuperAdmin already exists
        if (superAdminRepository.count() == 0) {
            SuperAdmin superAdmin = new SuperAdmin();
            superAdmin.setAdminName("System Super Admin");
            superAdmin.setEmail("superadmin@myapp.com"); // Use this for login
            // **IMPORTANT**: Password must be securely encoded
            superAdmin.setPassword(passwordEncoder.encode("adminpass123"));
            // Role is defaulted in the entity

            superAdminRepository.save(superAdmin);
            System.out.println("✅ Initial SuperAdmin created: superadmin@myapp.com / adminpass123");
        }
    }
}
