package com.formation.projet.vente_voitures.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "modeles")
public class Modele {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public String getNomModele() {
        return nomModele;
    }

    public Long getId() {
        return id;
    }

    @Column(name = "nom_modele")
    private String nomModele;

    public void setNomModele(String nomModele) {
        this.nomModele = nomModele;
    }
}
