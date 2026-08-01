package com.smartlearninghub;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Entry point for the Smart Learning Hub backend application.
 */
@SpringBootApplication
public class SmartLearningHubApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartLearningHubApplication.class, args);
    }

    @Bean
    public CommandLineRunner forceAdminPasswordReset(JdbcTemplate jdbcTemplate, PasswordEncoder passwordEncoder) {
        return args -> {
            System.out.println("====== STARTING FORCED ADMIN PASSWORD RESET ======");
            try {
                // Generates the hash using the app's native Spring Security BCrypt bean configuration
                String encodedPassword = passwordEncoder.encode("Password@123");
                
                int rows = jdbcTemplate.update(
                    "UPDATE users SET password = ? WHERE email = ?", 
                    encodedPassword, "admin@smartlearninghub.com"
                );
                
                if (rows > 0) {
                    System.out.println("====== SUCCESS: ADMIN PASSWORD RESET TO Password@123 ======");
                } else {
                    System.out.println("====== ERROR: admin@smartlearninghub.com NOT FOUND IN DATABASE ======");
                }
            } catch (Exception e) {
                System.err.println("====== FAILED TO RESET PASSWORD: " + e.getMessage() + " ======");
            }
        };
    }
}
