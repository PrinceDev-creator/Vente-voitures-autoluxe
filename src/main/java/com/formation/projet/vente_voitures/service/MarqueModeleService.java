package com.formation.projet.vente_voitures.service;

import com.formation.projet.vente_voitures.dto.MarqueModeleRequest;
import com.formation.projet.vente_voitures.entity.Marque;
import com.formation.projet.vente_voitures.entity.MarqueModele;
import com.formation.projet.vente_voitures.entity.Modele;
import com.formation.projet.vente_voitures.enums.TypeConsommation;
import com.formation.projet.vente_voitures.exception.MarqueModeleNotFoundException;
import com.formation.projet.vente_voitures.repository.MarqueModeleRepository;
import com.formation.projet.vente_voitures.repository.MarqueRepository;
import com.formation.projet.vente_voitures.repository.ModeleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MarqueModeleService {

    private final MarqueModeleRepository marqueModeleRepository;
    private final MarqueRepository marqueRepository;
    private final ModeleRepository modeleRepository;

    public MarqueModeleService(
            MarqueModeleRepository marqueModeleRepository,
            MarqueRepository marqueRepository,
            ModeleRepository modeleRepository
    ) {
        this.marqueModeleRepository = marqueModeleRepository;
        this.marqueRepository = marqueRepository;
        this.modeleRepository = modeleRepository;
    }

    public MarqueModele create(MarqueModeleRequest dto) {

        // Vérifier si la combinaison existe déjà
        if (marqueModeleRepository.existsByMarqueIdAndModeleId(dto.getMarqueId(), dto.getModeleId())) {
            throw new RuntimeException("Cette combinaison marque/modèle existe déjà");
        }

        Marque marque = marqueRepository.findById(dto.getMarqueId())
                .orElseThrow(() -> new RuntimeException("Marque non trouvée : " + dto.getMarqueId()));

        Modele modele = modeleRepository.findById(dto.getModeleId())
                .orElseThrow(() -> new RuntimeException("Modèle non trouvé : " + dto.getModeleId()));

        TypeConsommation typeConsommation = dto.getTypeConsommation();
        MarqueModele marqueModele = new MarqueModele(marque,modele,typeConsommation);

        return marqueModeleRepository.save(marqueModele);
    }

    public List<MarqueModele> getAll() {
        return marqueModeleRepository.findAll();
    }

    public MarqueModele getById(Long id) {
        return marqueModeleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MarqueModele non trouvé : " + id));
    }

    public List<MarqueModele> getByMarque(Long marqueId) {
        return marqueModeleRepository.findByMarqueId(marqueId);
    }

    public List<MarqueModele> getByModele(Long modeleId) {
        return marqueModeleRepository.findByModeleId(modeleId);
    }

    public List<MarqueModele> getByTypeConsommation(TypeConsommation type) {
        return marqueModeleRepository.findByTypeConsommation(type);
    }

    public MarqueModele update(Long id, MarqueModeleRequest dto) {

        MarqueModele marqueModele = marqueModeleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MarqueModele non trouvé : " + id));

        if (dto.getTypeConsommation() != null) {
            marqueModele.setTypeConsommation(dto.getTypeConsommation());
        }

        if (dto.getMarqueId() != null) {
            Marque marque = marqueRepository.findById(dto.getMarqueId())
                    .orElseThrow(() -> new RuntimeException("Marque non trouvée : " + dto.getMarqueId()));
            marqueModele.setMarque(marque);
        }

        if (dto.getModeleId() != null) {
            Modele modele = modeleRepository.findById(dto.getModeleId())
                    .orElseThrow(() -> new RuntimeException("Modèle non trouvé : " + dto.getModeleId()));
            marqueModele.setModele(modele);
        }

        return marqueModeleRepository.save(marqueModele);
    }

    public void delete(Long id) {
        if (!marqueModeleRepository.existsById(id)) {
            throw new RuntimeException("MarqueModele non trouvé : " + id);
        }
        marqueModeleRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<MarqueModele> getByFiltres(
            Long marqueId,
            Long modeleId,
            TypeConsommation typeConsommation
    ) {
        return marqueModeleRepository.findByFiltres(marqueId, modeleId, typeConsommation);
    }

    @Transactional(readOnly = true)
    public MarqueModele getByMarqueNomAndModeleNomAndTypeConsommation(
            String marqueNom,
            String modeleNom,
            TypeConsommation typeConsommation
    ) {
        return marqueModeleRepository
                .findByMarqueNomMarqueAndModeleNomModeleAndTypeConsommation(
                        marqueNom, modeleNom, typeConsommation
                )
                .orElseThrow(MarqueModeleNotFoundException::new);
    }
}
