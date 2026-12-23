package com.sabarinathan.Project_A_Backend.service;

import com.sabarinathan.Project_A_Backend.model.User;
import com.sabarinathan.Project_A_Backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class LoginService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Integer login(String email, String password) {
        if (email == null || password == null || email.isBlank() || password.isBlank()) {
            return 0;
        }

        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);

        return userRepository.findByEmail(normalizedEmail)
                .filter(user -> passwordEncoder.matches(password, user.getPassword()))
                .map(user -> 1)
                .orElse(0);
    }

    public boolean register(String email, String password) {
        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(normalizedEmail)) {
            return false;
        }

        String encodedPassword = passwordEncoder.encode(password);
        userRepository.save(new User(normalizedEmail, encodedPassword));
        return true;
    }
}
