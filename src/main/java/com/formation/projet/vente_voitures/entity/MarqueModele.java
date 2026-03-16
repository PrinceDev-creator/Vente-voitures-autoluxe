package com.formation.projet.vente_voitures.entity;

import com.formation.projet.vente_voitures.enums.TypeConsommation;
import jakarta.persistence.*;

@Entity
@Table(name = "marque_modeles")
public class MarqueModele {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TypeConsommation typeConsommation;

    @ManyToOne
    @JoinColumn(name = "marque_id", nullable = false)
    private Marque marque;

    @ManyToOne
    @JoinColumn(name = "modele_id", nullable = false)
    private Modele modele;

    public MarqueModele(Marque marque, Modele modele, TypeConsommation typeConsommation) {
        this.marque = marque;
        this.modele = modele;
        this.typeConsommation = typeConsommation;
    }

    public MarqueModele() {

    }

    public void setTypeConsommation(TypeConsommation typeConsommation) {
    }

    public void setMarque(Marque marque) {
    }

    public void setModele(Modele modele) {
    }

    public Long getId() {
        return id;
    }

    public TypeConsommation getTypeConsommation() {
        return typeConsommation;
    }

    public Marque getMarque() {
        return marque;
    }

    public Modele getModele() {
        return modele;
    }

}
