package com.formation.projet.vente_voitures.controller;

import com.formation.projet.vente_voitures.dto.LoginRequest;
import com.formation.projet.vente_voitures.dto.RegisterRequest;
import com.formation.projet.vente_voitures.entity.Utilisateur;
import com.formation.projet.vente_voitures.enums.UtilisateurRole;
import com.formation.projet.vente_voitures.service.AuthService;
import com.formation.projet.vente_voitures.service.UtilisateurService;
import com.formation.projet.vente_voitures.utils.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final AuthService authService;
    private final UtilisateurService utilisateurService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            AuthService authService,
            UtilisateurService utilisateurService
    ) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.authService = authService;
        this.utilisateurService = utilisateurService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request, @RequestParam String role) {
        System.out.println("login email: " + request.getEmail());

        String email = request.getEmail();
        Optional<UtilisateurRole> utilisateurRole = utilisateurService.isValidRole(role);

        if (
                (utilisateurService.isClient(email)  && Objects.equals(role, "client"))  ||
                        (utilisateurService.isAdmin(email)   && Objects.equals(role, "admin"))   ||
                        (utilisateurService.isManager(email) && Objects.equals(role, "manager"))
        ) {
            if (utilisateurRole.isPresent()) {

                UtilisateurRole utilisateurRoleFound = utilisateurRole.get();
                String emailAndRole = request.getEmail() + ":" + utilisateurRoleFound;
                System.out.println("emailAndRole: " + emailAndRole);

                Authentication authentication = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                emailAndRole,
                                request.getPassword()
                        )
                );

                if (authentication.isAuthenticated()) {
                    System.out.println("isAuthenticated");

                    String token = jwtService.generateToken(request.getEmail(), utilisateurRoleFound);

                    Map<String, String> response = new HashMap<>();
                    response.put("token", token);

                    return ResponseEntity.ok(response);
                }
            }
            throw new RuntimeException("Authentification impossible");
        }
        throw new RuntimeException("Email ou mot de passe incorrect");
    }

    @PostMapping("/register")
    public ResponseEntity<Utilisateur> register(
            @RequestBody RegisterRequest request,
            @RequestParam String role
    ) {
        System.out.println("register email: " + request.getEmail());
        Utilisateur utilisateur = authService.register(request, role);
        return ResponseEntity.ok(utilisateur);
    }
}