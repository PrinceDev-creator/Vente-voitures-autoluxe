package com.formation.projet.vente_voitures.exception;

public class AchatImpossibleException extends RuntimeException {
    public AchatImpossibleException(String message) {
        super("Achat impossible : " + message);
    }
}