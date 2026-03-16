package com.formation.projet.vente_voitures.repository;

import com.formation.projet.vente_voitures.entity.StockVoiture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StockVoituresRepository extends JpaRepository<StockVoiture, Long> {

    // Tous les stocks d'un marque-modele
    List<StockVoiture> findByMarqueModeleId(Long marqueModeleId);

    // Stocks encore disponibles (quantite > 0)
    List<StockVoiture> findByQuantiteGreaterThan(int quantite);

    // Stocks par année de fabrication
    List<StockVoiture> findByAnneeDeFabrication(int annee);

    // Stocks expirés (quantite = 0)
    List<StockVoiture> findByQuantite(int quantite);

    @Query("""
    SELECT s FROM StockVoiture s
    WHERE (:anneeDeFabrication IS NULL OR s.anneeDeFabrication = :anneeDeFabrication)
    AND   (:couleur            IS NULL OR s.couleur = :couleur)
    AND   (:nombrePortes       IS NULL OR s.nombrePortes = :nombrePortes)
    AND   (:nombreSieges       IS NULL OR s.nombreSieges = :nombreSieges)
    AND   (:moteur             IS NULL OR s.moteur = :moteur)
    AND   (:quantite           IS NULL OR s.quantite > :quantite)
    AND   (:marqueModeleId     IS NULL OR s.marqueModele.id = :marqueModeleId)
""")
    List<StockVoiture> findByFiltres(
            @Param("anneeDeFabrication") Integer anneeDeFabrication,
            @Param("couleur")            String couleur,
            @Param("nombrePortes")       Integer nombrePortes,
            @Param("nombreSieges")       Integer nombreSieges,
            @Param("moteur")             String moteur,
            @Param("quantite")           Integer quantite,
            @Param("marqueModeleId")     Long marqueModeleId
    );
}