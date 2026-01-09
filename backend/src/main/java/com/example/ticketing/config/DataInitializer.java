package com.example.ticketing.config;

import com.example.ticketing.model.Role;
import com.example.ticketing.model.User;
import com.example.ticketing.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder encoder) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.save(new User("admin@example.com", encoder.encode("admin123"), "Admin", Role.ADMIN));
                userRepository.save(new User("agent@example.com", encoder.encode("agent123"), "Agent", Role.AGENT));
                userRepository.save(new User("user@example.com", encoder.encode("user123"), "User", Role.USER));
            }
        };
    }
}
