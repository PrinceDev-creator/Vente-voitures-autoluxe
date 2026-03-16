package com.formation.projet.vente_voitures.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "achats")
public class Achat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "quantite", nullable = false)
    private Integer quantite;

    @Column(name = "montant_total", nullable = false)
    private Double montantTotal;

    @Column(name = "devise")
    private String devise = "XOF";

    @Column(name = "created_at")
    private LocalDate createdAt;

    // ── Relations ─────────────────────────────────────────────

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Utilisateur client;

    @ManyToOne
    @JoinColumn(name = "stock_voiture_id", nullable = false)
    private StockVoiture stockVoiture;

    // ── Lifecycle ─────────────────────────────────────────────

    @PrePersist
    public void prePersist() {
        createdAt = LocalDate.now();
    }

    // ── Getters ───────────────────────────────────────────────

    public Long getId() { return id; }
    public Integer getQuantite() { return quantite; }
    public Double getMontantTotal() { return montantTotal; }
    public String getDevise() { return devise; }
    public LocalDate getCreatedAt() { return createdAt; }
    public Utilisateur getClient() { return client; }
    public StockVoiture getStockVoiture() { return stockVoiture; }

    // ── Setters ───────────────────────────────────────────────

    public void setQuantite(Integer quantite) { this.quantite = quantite; }
    public void setMontantTotal(Double montantTotal) { this.montantTotal = montantTotal; }
    public void setDevise(String devise) { this.devise = devise; }
    public void setClient(Utilisateur client) { this.client = client; }
    public void setStockVoiture(StockVoiture stockVoiture) { this.stockVoiture = stockVoiture; }
}