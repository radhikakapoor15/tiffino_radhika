package com.example.tiffino.security;

import com.example.tiffino.entity.SuperAdmin;
import com.example.tiffino.repository.SuperAdminRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Custom implementation of Spring Security's UserDetailsService.
 * This service is used to fetch user details (password, role, etc.) from the database
 * during the authentication (login) process.
 * (यह क्लास लॉगिन प्रक्रिया के दौरान डेटाबेस से यूजर की डिटेल्स प्राप्त करने के लिए उपयोग की जाती है।)
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final SuperAdminRepository superAdminRepository;

    // Constructor Injection (Dependency Injection ke liye best practice)
    public CustomUserDetailsService(SuperAdminRepository superAdminRepository) {
        this.superAdminRepository = superAdminRepository;
    }

    /**
     * Loads the user details based on the provided email (which acts as the username).
     * (दिए गए ईमेल (जिसे यूजरनेम माना जाता है) के आधार पर यूजर की डिटेल्स लोड करता है।)
     */
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Only checking SuperAdmin table as per requirement
        Optional<SuperAdmin> adminOptional = superAdminRepository.findByEmail(email);

        if (adminOptional.isPresent()) {
            SuperAdmin sa = adminOptional.get();
            // Build Spring Security UserDetails object
            return User.builder()
                    .username(sa.getEmail())
                    // Stored password is used for comparison
                    .password(sa.getPassword())
                    // Role is assigned from the entity (e.g., SUPER_ADMIN)
                    .roles(sa.getRole().name())
                    .build();
        }

        // Throw exception if the user is not found
        throw new UsernameNotFoundException("User not found with email: " + email);
    }
}
