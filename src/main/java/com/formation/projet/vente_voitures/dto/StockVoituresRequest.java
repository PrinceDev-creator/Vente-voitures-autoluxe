package com.formation.projet.vente_voitures.dto;

public class StockVoituresRequest {

    private int anneeDeFabrication;
    private int nombrePortes;
    private int nombreSieges;
    private Double prixUnitaire;
    private String moteur;
    private Integer quantite;
    private Long marqueModeleId;

    // ── Getters ───────────────────────────────────────────────
    public int getAnneeDeFabrication() { return anneeDeFabrication; }
    public int getNombrePortes() { return nombrePortes; }
    public int getNombreSieges() { return nombreSieges; }
    public Double getPrixUnitaire() { return prixUnitaire; }
    public String getMoteur() { return moteur; }
    public Integer getQuantite() { return quantite; }
    public Long getMarqueModeleId() { return marqueModeleId; }

    // ── Setters ───────────────────────────────────────────────
    public void setAnneeDeFabrication(int anneeDeFabrication) { this.anneeDeFabrication = anneeDeFabrication; }
    public void setNombrePortes(int nombrePortes) { this.nombrePortes = nombrePortes; }
    public void setNombreSieges(int nombreSieges) { this.nombreSieges = nombreSieges; }
    public void setPrixUnitaire(Double prixUnitaire) { this.prixUnitaire = prixUnitaire; }
    public void setMoteur(String moteur) { this.moteur = moteur; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }
    public void setMarqueModeleId(Long marqueModeleId) { this.marqueModeleId = marqueModeleId; }
}