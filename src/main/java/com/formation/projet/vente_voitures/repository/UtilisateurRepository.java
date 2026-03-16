package com.formation.projet.vente_voitures.repository;

import com.formation.projet.vente_voitures.entity.Utilisateur;
import com.formation.projet.vente_voitures.enums.UtilisateurRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    Optional<Utilisateur> findByEmail(String email);

    @Query("SELECT u FROM Utilisateur u WHERE u.email = :email AND u.role = :role")
    Optional<Utilisateur> findByEmailAndRole(
            @Param("email") String email,
            @Param("role") UtilisateurRole role
    );

    boolean existsByEmail(String email);

    List<Utilisateur> findByRole(UtilisateurRole role);
}