package com.formation.projet.vente_voitures.service;

import com.formation.projet.vente_voitures.dto.StockVoituresRequest;
import com.formation.projet.vente_voitures.entity.MarqueModele;
import com.formation.projet.vente_voitures.entity.StockVoiture;
import com.formation.projet.vente_voitures.enums.TypeConsommation;
import com.formation.projet.vente_voitures.exception.AchatImpossibleException;
import com.formation.projet.vente_voitures.exception.StockVoitureNotFoundException;
import com.formation.projet.vente_voitures.repository.MarqueModeleRepository;
import com.formation.projet.vente_voitures.repository.StockVoituresRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StockVoituresService {

    private final StockVoituresRepository stockVoituresRepository;
    private final MarqueModeleRepository marqueModeleRepository;
    private final MarqueModeleService marqueModeleService;

    public StockVoituresService(
            StockVoituresRepository stockVoituresRepository,
            MarqueModeleRepository marqueModeleRepository, MarqueModeleService marqueModeleService
    ) {
        this.stockVoituresRepository = stockVoituresRepository;
        this.marqueModeleRepository = marqueModeleRepository;
        this.marqueModeleService = marqueModeleService;
    }

    // ── CREATE ────────────────────────────────────────────────
    @Transactional
    public StockVoiture create(StockVoituresRequest dto) {

        MarqueModele marqueModele = marqueModeleRepository.findById(dto.getMarqueModeleId())
                .orElseThrow(() -> new RuntimeException("MarqueModele non trouvé : " + dto.getMarqueModeleId()));

        StockVoiture stock = new StockVoiture();
        stock.setAnneeDeFabrication(dto.getAnneeDeFabrication());
        stock.setNombrePortes(dto.getNombrePortes());
        stock.setNombreSieges(dto.getNombreSieges());
        stock.setPrix_unitaire(dto.getPrixUnitaire());
        stock.setMoteur(dto.getMoteur());
        stock.setQuantite(dto.getQuantite());
        stock.setMarqueModele(marqueModele);

        return stockVoituresRepository.save(stock);
    }

    @Transactional(readOnly = true)
    public List<StockVoiture> getAll() {
        return stockVoituresRepository.findAll();
    }

    @Transactional(readOnly = true)
    public StockVoiture getById(Long id) {
        return stockVoituresRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stock non trouvé : " + id));
    }

    @Transactional(readOnly = true)
    public List<StockVoiture> getByMarqueModele(Long marqueModeleId) {
        return stockVoituresRepository.findByMarqueModeleId(marqueModeleId);
    }

    // ── READ EN STOCK (quantite > 0) ──────────────────────────
    @Transactional(readOnly = true)
    public List<StockVoiture> getEnStock() {
        return stockVoituresRepository.findByQuantiteGreaterThan(0);
    }

    // ── UPDATE ────────────────────────────────────────────────
    @Transactional
    public StockVoiture update(Long id, StockVoituresRequest dto) {

        StockVoiture stock = stockVoituresRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stock non trouvé : " + id));

        if (dto.getAnneeDeFabrication() != 0)
            stock.setAnneeDeFabrication(dto.getAnneeDeFabrication());
        if (dto.getNombrePortes() != 0)
            stock.setNombrePortes(dto.getNombrePortes());
        if (dto.getNombreSieges() != 0)
            stock.setNombreSieges(dto.getNombreSieges());
        if (dto.getPrixUnitaire() != null)
            stock.setPrix_unitaire(dto.getPrixUnitaire());
        if (dto.getMoteur() != null)
            stock.setMoteur(dto.getMoteur());
        if (dto.getQuantite() != null)
            stock.setQuantite(dto.getQuantite());
        if (dto.getMarqueModeleId() != null) {
            MarqueModele marqueModele = marqueModeleRepository.findById(dto.getMarqueModeleId())
                    .orElseThrow(() -> new RuntimeException("MarqueModele non trouvé : " + dto.getMarqueModeleId()));
            stock.setMarqueModele(marqueModele);
        }

        return stockVoituresRepository.save(stock);
    }

    @Transactional
    public StockVoiture updateQuantite(Long id, Integer quantite) {
        StockVoiture stock = stockVoituresRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stock non trouvé : " + id));
        stock.setQuantite(quantite);
        return stockVoituresRepository.save(stock);
    }

    @Transactional
    public void delete(Long id) {
        if (!stockVoituresRepository.existsById(id)) {
            throw new RuntimeException("Stock non trouvé : " + id);
        }
        stockVoituresRepository.deleteById(id);
    }

//    @Transactional(readOnly = true)
//    public List<StockVoitures> getByFiltres(
//            Integer anneeDeFabrication,
//            String couleur,
//            Integer nombrePortes,
//            Integer nombreSieges,
//            String moteur,
//            Integer quantite,
//            Long marqueModeleId
//    ) {
//        return stockVoituresRepository.findByFiltres(
//                anneeDeFabrication, couleur, nombrePortes, nombreSieges, moteur, quantite, marqueModeleId
//        );
//    }

    @Transactional(readOnly = true)
    public StockVoiture getStockForBuying(
            String marqueNom,
            String modeleNom,
            TypeConsommation typeConsommation,
            Integer anneeDeFabrication,
            String couleur,
            Integer nombrePortes,
            Integer nombreSieges,
            String moteur,
            Integer quantite
    ) {
        MarqueModele marqueModele = marqueModeleService
                .getByMarqueNomAndModeleNomAndTypeConsommation(
                        marqueNom, modeleNom, typeConsommation
                );

        // 2. Trouver le StockVoiture avec les filtres
        return stockVoituresRepository
                .findByFiltres(
                        anneeDeFabrication,
                        couleur,
                        nombrePortes,
                        nombreSieges,
                        moteur,
                        quantite,
                        marqueModele.getId()
                )
                .stream()
                .findFirst()
                .orElseThrow(StockVoitureNotFoundException::new);
    }
    
    @Transactional
    public void decrementerQuantite(Long stockId, int quantiteAchetee) {
        StockVoiture stock = stockVoituresRepository.findById(stockId)
                .orElseThrow(StockVoitureNotFoundException::new);

        int nouvelleQuantite = stock.getQuantite() - quantiteAchetee;

        if (nouvelleQuantite < 0) {
            throw new AchatImpossibleException("Quantité insuffisante en stock");
        }

        stock.setQuantite(nouvelleQuantite);
        stockVoituresRepository.save(stock);
    }
}