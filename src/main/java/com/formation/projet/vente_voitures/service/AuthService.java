package com.formation.projet.vente_voitures.service;

import com.formation.projet.vente_voitures.dto.RegisterRequest;
import com.formation.projet.vente_voitures.entity.Utilisateur;
import com.formation.projet.vente_voitures.enums.UtilisateurRole;
import com.formation.projet.vente_voitures.repository.UtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final UtilisateurService utilisateurService;

    public AuthService(
            UtilisateurRepository utilisateurRepository,
            PasswordEncoder passwordEncoder,
            UtilisateurService utilisateurService
    ) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
        this.utilisateurService = utilisateurService;
    }

    public Utilisateur register(RegisterRequest request, String role) {
        String email = request.getEmail();
        Optional<UtilisateurRole> utilisateurRole = utilisateurService.isValidRole(role);

        if (utilisateurRole.isPresent()) {

            if (utilisateurRepository.findByEmailAndRole(email, utilisateurRole.get()).isEmpty()) {

                String password    = passwordEncoder.encode(request.getPassword());
                String username    = request.getName();
                String phoneNumber = request.getPhoneNumber();
                String address     = request.getAddress();

                System.out.println("Utilisateur : " + username + " " + email + " "
                        + password + " " + phoneNumber + " " + address);

                Utilisateur utilisateur = new Utilisateur(
                        username,
                        password,
                        email,
                        phoneNumber,
                        address,
                        utilisateurRole.get()
                );

                return utilisateurRepository.save(utilisateur);
            }
        }
        throw new RuntimeException("Cet email est déjà utilisé pour ce rôle");
    }
}