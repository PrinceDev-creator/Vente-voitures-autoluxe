package com.formation.projet.vente_voitures.service;

import com.formation.projet.vente_voitures.entity.Utilisateur;
import com.formation.projet.vente_voitures.enums.UtilisateurRole;
import com.formation.projet.vente_voitures.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;

    public UtilisateurService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    // ── READ BY ID ────────────────────────────────────────────
    @Transactional(readOnly = true)
    public Optional<Utilisateur> getById(Long id) {
        return utilisateurRepository.findById(id);
    }

    // ── VALIDATION ROLE ───────────────────────────────────────
    public Optional<UtilisateurRole> isValidRole(String valueRole) {
        for (UtilisateurRole role : UtilisateurRole.values()) {
            if (role.name().equals(valueRole.trim().toUpperCase())) {
                return Optional.of(role);
            }
        }
        return Optional.empty();
    }

    public boolean isClient(String email) {
        Optional<Utilisateur> client = utilisateurRepository.findByEmailAndRole(
                email, UtilisateurRole.CLIENT
        );
        return client.isPresent();
    }

    public boolean isAdmin(String email) {
        Optional<Utilisateur> admin = utilisateurRepository.findByEmailAndRole(
                email, UtilisateurRole.ADMIN
        );
        return admin.isPresent();
    }

    public boolean isManager(String email) {
        Optional<Utilisateur> manager = utilisateurRepository.findByEmailAndRole(
                email, UtilisateurRole.MANAGER
        );
        return manager.isPresent();
    }

    public Optional<Utilisateur> getByEmail(String email) {
        return utilisateurRepository.findByEmail(email);
    }
}