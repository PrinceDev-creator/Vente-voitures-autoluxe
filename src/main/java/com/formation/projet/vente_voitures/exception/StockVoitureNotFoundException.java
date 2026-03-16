package com.formation.projet.vente_voitures.exception;

public class StockVoitureNotFoundException extends RuntimeException {
    public StockVoitureNotFoundException() {
        super("StockVoiture non trouvé pour les critères fournis");
    }
}