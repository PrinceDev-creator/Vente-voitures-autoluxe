package com.formation.projet.vente_voitures.service;

import com.formation.projet.vente_voitures.dto.MarqueRequest;
import com.formation.projet.vente_voitures.entity.Marque;
import com.formation.projet.vente_voitures.repository.MarqueRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarqueService {

    private final MarqueRepository marqueRepository;

    public MarqueService(MarqueRepository marqueRepository) {
        this.marqueRepository = marqueRepository;
    }

    public Marque create(MarqueRequest dto) {
        if (marqueRepository.existsByNomMarque(dto.getNomMarque())) {
            throw new RuntimeException("Marque déjà existante : " + dto.getNomMarque());
        }
        Marque marque = new Marque();
        marque.setNomMarque(dto.getNomMarque());
        return marqueRepository.save(marque);
    }

    public List<Marque> getAll() {
        return marqueRepository.findAll();
    }

    public Marque getById(Long id) {
        return marqueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marque non trouvée : " + id));
    }

    public Marque update(Long id, MarqueRequest dto) {
        Marque marque = marqueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marque non trouvée : " + id));
        marque.setNomMarque(dto.getNomMarque());
        return marqueRepository.save(marque);
    }

    public void delete(Long id) {
        if (!marqueRepository.existsById(id)) {
            throw new RuntimeException("Marque non trouvée : " + id);
        }
        marqueRepository.deleteById(id);
    }
}