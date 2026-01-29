package com.carmanagement.config;

import com.carmanagement.entity.Role;
import com.carmanagement.entity.User;
import com.carmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            log.info("Initializing default users...");
            
            // Create admin user
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@carmanagement.com");
            admin.setFirstName("Admin");
            admin.setLastName("User");
            admin.setRole(Role.ADMIN);
            admin.setEnabled(true);
            userRepository.save(admin);
            
            // Create regular user
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setEmail("user@carmanagement.com");
            user.setFirstName("Regular");
            user.setLastName("User");
            user.setRole(Role.USER);
            user.setEnabled(true);
            userRepository.save(user);
            
            log.info("Default users created successfully");
            log.info("Admin credentials - username: admin, password: admin123");
            log.info("User credentials - username: user, password: user123");
        }
    }
}
