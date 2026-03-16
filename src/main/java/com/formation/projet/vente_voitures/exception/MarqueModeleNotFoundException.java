package com.formation.projet.vente_voitures.exception;

public class MarqueModeleNotFoundException extends RuntimeException {
    public MarqueModeleNotFoundException() {
        super("MarqueModele non trouvé pour les critères fournis");
    }
}

