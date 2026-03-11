package com.example.ticket.controller;

import com.example.ticket.model.User;
import com.example.ticket.repository.UserRepository;
import com.example.ticket.security.JwtUtil;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "OK");
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody User user) {
    if (userRepository.existsByEmail(user.getEmail())) {
        Map<String, Object> error = Map.of("error", "Email déjà utilisé");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error); 
    }

    user.setPassword(passwordEncoder.encode(user.getPassword()));
    User saved = userRepository.save(user);
    String token = jwtUtil.generateToken(saved.getEmail(), saved.getId());

    Map<String, Object> response = new HashMap<>();
    response.put("message", "Utilisateur créé");
    response.put("userId", saved.getId());
    response.put("email", saved.getEmail());
    response.put("token", token);

    return ResponseEntity.status(HttpStatus.CREATED).body(response); 
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody User request) {
        Map<String, Object> response = new HashMap<>();

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Utilisateur non trouvé"));
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Mot de passe incorrect"));
        }

       

        // Génération du token JWT
        String token = jwtUtil.generateToken(user.getEmail(), user.getId());

        response.put("message", "Connexion réussie");
        response.put("userId", user.getId());
        response.put("token", token);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/logout")
    public Map<String, String> logout() {
        return Map.of("message", "Supprimez le token côté client");
    }
}
