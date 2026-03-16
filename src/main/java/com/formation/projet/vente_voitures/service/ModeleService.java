package com.formation.projet.vente_voitures.service;

import com.formation.projet.vente_voitures.dto.ModeleRequest;
import com.formation.projet.vente_voitures.entity.Modele;
import com.formation.projet.vente_voitures.repository.ModeleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModeleService {

    private final ModeleRepository modeleRepository;

    public ModeleService(ModeleRepository modeleRepository) {
        this.modeleRepository = modeleRepository;
    }

    public Modele create(ModeleRequest dto) {
        if (modeleRepository.existsByNomModele(dto.getNomModele())) {
            throw new RuntimeException("Modèle déjà existant : " + dto.getNomModele());
        }
        Modele modele = new Modele();
        modele.setNomModele(dto.getNomModele());
        return modeleRepository.save(modele);
    }

    public List<Modele> getAll() {
        return modeleRepository.findAll();
    }

    public Modele getById(Long id) {
        return modeleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Modèle non trouvé : " + id));
    }

    public Modele update(Long id, ModeleRequest dto) {
        Modele modele = modeleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Modèle non trouvé : " + id));
        modele.setNomModele(dto.getNomModele());
        return modeleRepository.save(modele);
    }

    public void delete(Long id) {
        if (!modeleRepository.existsById(id)) {
            throw new RuntimeException("Modèle non trouvé : " + id);
        }
        modeleRepository.deleteById(id);
    }
}