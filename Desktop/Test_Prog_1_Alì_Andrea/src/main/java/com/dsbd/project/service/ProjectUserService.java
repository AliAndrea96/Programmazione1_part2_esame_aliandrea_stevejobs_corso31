package com.dsbd.project.service;

import com.dsbd.project.entity.User;
import com.dsbd.project.security.JwtUtils;
import com.dsbd.project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Optional;

@Service
public class ProjectUserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils; // Iniettato correttamente

    // -------------------------------------------------------------------
    // METODI CHIAMATI DAL CONTROLLER
    // -------------------------------------------------------------------

    public User register(User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use.");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if (user.getCredit() == null || user.getCredit().compareTo(BigDecimal.ZERO) < 0) {
            user.setCredit(BigDecimal.ZERO);
        }

        // Imposta ruolo di default USER se non presente
        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            user.setRoles(Collections.singletonList("USER"));
        }

        return userRepository.save(user);
    }

    // Qui il Controller chiama generateAccessToken, che a sua volta chiama JwtUtils.generateJwtToken
    public String generateAccessToken(String email) {
        return jwtUtils.generateJwtToken(email);
    }

    // Qui il Controller chiama generateRefreshToken, che a sua volta chiama JwtUtils.generateRefreshToken
    public String generateRefreshToken(String email) {
        return jwtUtils.generateRefreshToken(email);
    }

    // -------------------------------------------------------------------
    // METODI ESISTENTI
    // -------------------------------------------------------------------

    public Optional<User> getByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public Optional<User> topUpCredit(Integer userId, BigDecimal amount) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setCredit(user.getCredit().add(amount));
            return Optional.of(userRepository.save(user));
        }
        return Optional.empty();
    }

    // Utilità per persistere modifiche all'utente (es. dopo acquisto)
    public User save(User user) {
        return userRepository.save(user);
    }
}
