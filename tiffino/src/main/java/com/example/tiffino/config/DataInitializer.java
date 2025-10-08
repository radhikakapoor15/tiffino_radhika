package com.example.tiffino.config;

import com.example.tiffino.entity.SuperAdmin;
import com.example.tiffino.repository.SuperAdminRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    @Autowired
    private SuperAdminRepository superAdminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void init() {
        // Check if a super admin already exists
        if (!superAdminRepository.existsByEmail("superadmin@tiffino.com")) {
            SuperAdmin superAdmin = new SuperAdmin();
            superAdmin.setAdminName("Super Admin");
            superAdmin.setEmail("superadmin@tiffino.com");
            // IMPORTANT: Always encode the password before saving!
            superAdmin.setPassword(passwordEncoder.encode("superadmin123"));
            superAdminRepository.save(superAdmin);
            System.out.println(">>>> Super Admin created successfully! <<<<");
        }
    }
}