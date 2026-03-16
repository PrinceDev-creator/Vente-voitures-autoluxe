package com.formation.projet.vente_voitures.dto;

import com.formation.projet.vente_voitures.enums.TypeConsommation;

public class MarqueModeleRequest {
    private Long id;
    private TypeConsommation typeConsommation;
    private Long marqueId;
    private Long modeleId;

    // Constructeurs
    public MarqueModeleRequest() {}

    public MarqueModeleRequest(Long id, TypeConsommation typeConsommation, Long marqueId, Long modeleId) {
        this.id = id;
        this.typeConsommation = typeConsommation;
        this.marqueId = marqueId;
        this.modeleId = modeleId;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public TypeConsommation getTypeConsommation() { return typeConsommation; }
    public void setTypeConsommation(TypeConsommation typeConsommation) { this.typeConsommation = typeConsommation; }
    public Long getMarqueId() { return marqueId; }
    public void setMarqueId(Long marqueId) { this.marqueId = marqueId; }
    public Long getModeleId() { return modeleId; }
    public void setModeleId(Long modeleId) { this.modeleId = modeleId; }
}