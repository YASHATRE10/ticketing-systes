package com.example.ticketing.service;

import com.example.ticketing.dto.RegisterUserRequest;
import com.example.ticketing.dto.UserSummary;
import com.example.ticketing.model.Role;
import com.example.ticketing.model.User;
import com.example.ticketing.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserSummary> listUsers() {
        return userRepository.findAll().stream()
                .map(u -> new UserSummary(u.getId(), u.getEmail(), u.getFullName(), u.getRole()))
                .collect(Collectors.toList());
    }

    @Transactional
    public UserSummary createUser(RegisterUserRequest req) {
        User user = new User(req.getEmail(), passwordEncoder.encode(req.getPassword()), req.getFullName(), req.getRole());
        userRepository.save(user);
        return new UserSummary(user.getId(), user.getEmail(), user.getFullName(), user.getRole());
    }

    @Transactional
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }

    @Transactional
    public UserSummary updateRole(Long userId, Role role) {
        User user = userRepository.findById(userId).orElseThrow();
        user.setRole(role);
        return new UserSummary(user.getId(), user.getEmail(), user.getFullName(), user.getRole());
    }

    public User getById(Long id) {
        return userRepository.findById(id).orElseThrow();
    }
}
