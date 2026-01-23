package tn.tunisair.rh.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import tn.tunisair.rh.security.JwtUtils;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*") // Permet au Frontend de communiquer avec cette API
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    public AuthController(AuthenticationManager authenticationManager, JwtUtils jwtUtils) {
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        try {
            // 1. Authentification : Spring Security vérifie l'email et le password
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.get("email"),
                            loginRequest.get("password")
                    )
            );

            // 2. Si l'auth est réussie, on génère le Token JWT
            String email = loginRequest.get("email");
            String token = jwtUtils.generateToken(email);

            // 3. On prépare la réponse pour le Frontend
            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            response.put("email", email);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            // AJOUTE CETTE LIGNE : Elle va afficher l'erreur précise dans IntelliJ
            e.printStackTrace();

            Map<String, String> error = new HashMap<>();
            error.put("error", "Email ou mot de passe incorrect");
            return ResponseEntity.status(401).body(error);
        }
    }
}