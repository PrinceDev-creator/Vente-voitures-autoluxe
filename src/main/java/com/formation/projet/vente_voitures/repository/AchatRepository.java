package com.formation.projet.vente_voitures.repository;

import com.formation.projet.vente_voitures.entity.Achat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AchatRepository extends JpaRepository<Achat, Long> {

    // Achats d'un client
    List<Achat> findByClientId(Long clientId);

    // Achats d'un stock voiture
    List<Achat> findByStockVoitureId(Long stockVoitureId);

    // Achats par date
    List<Achat> findByCreatedAt(LocalDate date);

    // Achats entre deux dates
    List<Achat> findByCreatedAtBetween(LocalDate debut, LocalDate fin);
}