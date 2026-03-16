package com.formation.projet.vente_voitures.service;

import com.formation.projet.vente_voitures.entity.Utilisateur;
import com.formation.projet.vente_voitures.enums.UtilisateurRole;
import com.formation.projet.vente_voitures.repository.UtilisateurRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserDetailsAuthService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;

    public UserDetailsAuthService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String emailAndRole) throws UsernameNotFoundException {

        // Séparer email et role
        String[] parts = emailAndRole.split(":");
        String email = parts[0];
        UtilisateurRole role = UtilisateurRole.valueOf(parts[1]);

        System.out.println("utilisateurRole: " + role);

        Utilisateur utilisateur = utilisateurRepository.findByEmailAndRole(email, role)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));

        System.out.println("role: "+utilisateur.getRole().name());
        return new org.springframework.security.core.userdetails.User(
                utilisateur.getEmail(),
                utilisateur.getPassword(),
                Collections.singletonList(
                        new SimpleGrantedAuthority("ROLE_" + utilisateur.getRole().name())
                )
        );
    }
}