package com.formation.projet.vente_voitures.dto;

import com.formation.projet.vente_voitures.enums.TypeConsommation;

public class AchatRequest {

    // ── Paramètres pour trouver le MarqueModele ───────────────
    private String marque;
    private String modele;
    private TypeConsommation typeConsommation;

    // ── Paramètres pour trouver le StockVoiture ───────────────
    private Integer anneeDeFabrication;
    private String couleur;
    private Integer nombrePortes;
    private Integer nombreSieges;
    private String moteur;
    private Integer quantite;

    // ── Getters ───────────────────────────────────────────────
    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public TypeConsommation getTypeConsommation() { return typeConsommation; }
    public Integer getAnneeDeFabrication() { return anneeDeFabrication; }
    public String getCouleur() { return couleur; }
    public Integer getNombrePortes() { return nombrePortes; }
    public Integer getNombreSieges() { return nombreSieges; }
    public String getMoteur() { return moteur; }
    public Integer getQuantite() { return quantite; }

    // ── Setters ───────────────────────────────────────────────
    public void setMarque(String marque) { this.marque = marque; }
    public void setModele(String modele) { this.modele = modele; }
    public void setTypeConsommation(TypeConsommation typeConsommation) { this.typeConsommation = typeConsommation; }
    public void setAnneeDeFabrication(Integer anneeDeFabrication) { this.anneeDeFabrication = anneeDeFabrication; }
    public void setCouleur(String couleur) { this.couleur = couleur; }
    public void setNombrePortes(Integer nombrePortes) { this.nombrePortes = nombrePortes; }
    public void setNombreSieges(Integer nombreSieges) { this.nombreSieges = nombreSieges; }
    public void setMoteur(String moteur) { this.moteur = moteur; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }
}