package com.formation.projet.vente_voitures.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "stock_voitures")
public class StockVoiture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="annee_de_fabrication")
    private int anneeDeFabrication;

    private String couleur;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name="nombre_de_portes")
    private int nombrePortes;

    @Column(name="nombre_de_sieges")
    private int nombreSieges;

    private static String devise = "XOF";

    private Double prix_unitaire;

    private String moteur;

    private Integer quantite;

    @Column(name = "created_at")
    private LocalDate createdAt;

//    @Column(name = "expired_at")
//    private LocalDate expiredAt;

    @ManyToOne
    @JoinColumn(name = "marque_modele_id")
    private MarqueModele marqueModele;

    @PrePersist
    public void prePersist(){
        createdAt = LocalDate.now();
    }

//    @PreUpdate
//    public void preUpdate(){
//        if(quantite == 0){
//            expiredAt = LocalDate.now();
//        }
//    }

    public Long getId() {
        return id;
    }

    public int getAnneeDeFabrication() {
        return anneeDeFabrication;
    }

    public int getNombrePortes() {
        return nombrePortes;
    }

    public int getNombreSieges() {
        return nombreSieges;
    }

    public static String getDevise() {
        return devise;
    }

    public Double getPrix_unitaire() {
        return prix_unitaire;
    }

    public String getMoteur() {
        return moteur;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

//    public LocalDate getExpiredAt() {
//        return expiredAt;
//    }

    public void setAnneeDeFabrication(int anneeDeFabrication) {
        this.anneeDeFabrication = anneeDeFabrication;
    }

    public void setNombrePortes(int nombrePortes) {
        this.nombrePortes = nombrePortes;
    }

    public void setNombreSieges(int nombreSieges) {
        this.nombreSieges = nombreSieges;
    }

    public static void setDevise(String devise) {
        StockVoiture.devise = devise;
    }

    public void setPrix_unitaire(Double unit_price) {
        this.prix_unitaire = unit_price;
    }

    public void setMoteur(String engine) {
        this.moteur = engine;
    }

    public void setQuantite(Integer quantity) {
        this.quantite = quantity;
    }


    public void setMarqueModele(MarqueModele marqueModele) {
        this.marqueModele = marqueModele;
    }

    public String getCouleur() {
        return couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
