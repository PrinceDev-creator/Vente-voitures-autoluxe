package com.formation.projet.vente_voitures.repository;

import com.formation.projet.vente_voitures.entity.Modele;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ModeleRepository extends JpaRepository<Modele, Long> {
    Optional<Modele> findByNomModele(String nomModele);
    boolean existsByNomModele(String nomModele);
}