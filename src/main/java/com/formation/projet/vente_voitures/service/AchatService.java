package com.formation.projet.vente_voitures.service;

import com.formation.projet.vente_voitures.dto.AchatRequest;
import com.formation.projet.vente_voitures.entity.Achat;
import com.formation.projet.vente_voitures.entity.StockVoiture;
import com.formation.projet.vente_voitures.entity.Utilisateur;
import com.formation.projet.vente_voitures.exception.AchatImpossibleException;
import com.formation.projet.vente_voitures.exception.ClientNotFoundException;
import com.formation.projet.vente_voitures.repository.AchatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AchatService {

    private final AchatRepository achatRepository;
    private final UtilisateurService clientService;
    private final StockVoituresService stockVoituresService;

    public AchatService(
            AchatRepository achatRepository,
            UtilisateurService clientService,
            StockVoituresService stockVoituresService
    ) {
        this.achatRepository = achatRepository;
        this.clientService = clientService;
        this.stockVoituresService = stockVoituresService;
    }

    // ── Effectuer un achat ────────────────────────────────────
    @Transactional
    public Achat buying(Long clientId, AchatRequest dto) {

        // 1. Vérifier que la quantité est valide
        if (dto.getQuantite() == null || dto.getQuantite() <= 0) {
            throw new AchatImpossibleException("La quantité doit être supérieure à 0");
        }

        // 2. Récupérer le client
        Utilisateur client = clientService.getById(clientId)
                .orElseThrow(() -> new ClientNotFoundException(clientId));

        // 3. Trouver le stock correspondant aux critères
        StockVoiture stockVoiture = stockVoituresService.getStockForBuying(
                dto.getMarque(),
                dto.getModele(),
                dto.getTypeConsommation(),
                dto.getAnneeDeFabrication(),
                dto.getCouleur(),
                dto.getNombrePortes(),
                dto.getNombreSieges(),
                dto.getMoteur(),
                dto.getQuantite()
        );

        // 4. Créer l'achat
        Achat achat = new Achat();
        achat.setClient(client);
        achat.setStockVoiture(stockVoiture);
        achat.setQuantite(dto.getQuantite());
        achat.setMontantTotal(stockVoiture.getPrix_unitaire() * dto.getQuantite());

        // 5. Décrémenter le stock
        stockVoituresService.decrementerQuantite(stockVoiture.getId(), dto.getQuantite());

        return achatRepository.save(achat);
    }
}