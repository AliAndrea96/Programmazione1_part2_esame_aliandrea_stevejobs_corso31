package com.dsbd.project.controller;

import com.dsbd.project.entity.User;
import com.dsbd.project.security.AuthResponse;
import com.dsbd.project.security.BasicAuthRequest;
import com.dsbd.project.service.ProjectUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;


import javax.validation.Valid;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(path = "") // Percorso di base vuoto, gli endpoint sono alla root (/)
public class UserController {

    @Autowired
    ProjectUserService userService;

    @Autowired
    AuthenticationManager authenticationManager;

    // ----------------------------------------------------
    // FASE 2: ENDPOINT PUBBLICI (Register & Login)
    // ----------------------------------------------------

    // POST /register - Registra un nuovo utente
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
        try {
            // Se l'email esiste già, il service dovrebbe gestire l'errore (es. EmailAlreadyExistsException)
            User newUser = userService.register(user);
            // 201 Created
            return new ResponseEntity<>(newUser, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            // Gestione generica per esempio se l'email esiste già o fallisce la validazione
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // POST /login - Verifica credenziali e restituisce JWT
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody BasicAuthRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);

            String email = authentication.getName();
            String accessToken = userService.generateAccessToken(email);
            String refreshToken = userService.generateRefreshToken(email);

            return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken));
        } catch (AuthenticationException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenziali non valide");
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Errore durante il login");
        }
    }


    // ----------------------------------------------------
    // FASE 2: ENDPOINT AUTENTICATI (/me, /me/credit/toup)
    // ----------------------------------------------------

    // GET /me - Restituisce i dati dell'utente autenticato
    @GetMapping(path = "/me")
    public ResponseEntity<User> getAuthenticatedUser(@AuthenticationPrincipal UserDetails userDetails) {

        // userDetails.getUsername() contiene l'email dell'utente autenticato dal JWT
        return userService.getByEmail(userDetails.getUsername())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PATCH /me/credit/toup - Ricarica il proprio credito
    @PatchMapping(path = "/me/credit/toup")
    public ResponseEntity<User> topUpCredit(@AuthenticationPrincipal UserDetails userDetails, @RequestBody Map<String, BigDecimal> body) {
        BigDecimal amount = body.get("amount");

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        // Recuperiamo l'ID dell'utente autenticato
        Optional<User> optionalUser = userService.getByEmail(userDetails.getUsername());

        if (optionalUser.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Integer userId = optionalUser.get().getId();

        return userService.topUpCredit(userId, amount)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
