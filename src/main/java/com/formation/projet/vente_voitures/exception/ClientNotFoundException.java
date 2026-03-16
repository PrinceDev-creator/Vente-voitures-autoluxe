package com.formation.projet.vente_voitures.exception;

public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(Long id) {
        super("Client non trouvé : " + id);
    }
}
