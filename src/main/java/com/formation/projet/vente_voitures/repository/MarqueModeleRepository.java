package com.formation.projet.vente_voitures.repository;

import com.formation.projet.vente_voitures.entity.MarqueModele;
import com.formation.projet.vente_voitures.enums.TypeConsommation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MarqueModeleRepository extends JpaRepository<MarqueModele, Long> {
    List<MarqueModele> findByMarqueId(Long marqueId);
    List<MarqueModele> findByModeleId(Long modeleId);
    List<MarqueModele> findByTypeConsommation(TypeConsommation typeConsommation);
    boolean existsByMarqueIdAndModeleId(Long marqueId, Long modeleId);

    @Query("""
    SELECT m FROM MarqueModele m
    WHERE m.marque.id = :marqueId
    AND   m.modele.id = :modeleId
    AND   m.typeConsommation = :typeConsommation
""")
    List<MarqueModele> findByFiltres(
            @Param("marqueId")         Long marqueId,
            @Param("modeleId")         Long modeleId,
            @Param("typeConsommation") TypeConsommation typeConsommation
    );

    Optional<MarqueModele> findByMarqueNomMarqueAndModeleNomModeleAndTypeConsommation(
            String nomMarque,
            String nomModele,
            TypeConsommation typeConsommation
    );
}
