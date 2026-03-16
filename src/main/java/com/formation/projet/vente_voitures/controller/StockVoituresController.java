package com.formation.projet.vente_voitures.controller;

import com.formation.projet.vente_voitures.dto.StockVoituresRequest;
import com.formation.projet.vente_voitures.entity.StockVoiture;
import com.formation.projet.vente_voitures.http.StockVoituresHttp;
import com.formation.projet.vente_voitures.service.StockVoituresService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StockVoituresController {

    private final StockVoituresService stockVoituresService;

    public StockVoituresController(StockVoituresService stockVoituresService) {
        this.stockVoituresService = stockVoituresService;
    }

    @PostMapping(StockVoituresHttp.CREATE)
    public ResponseEntity<StockVoiture> create(@RequestBody StockVoituresRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stockVoituresService.create(dto));
    }

    @GetMapping(StockVoituresHttp.GET_ALL)
    public ResponseEntity<List<StockVoiture>> getAll() {
        return ResponseEntity.ok(stockVoituresService.getAll());
    }

    @GetMapping(StockVoituresHttp.GET_BY_ID)
    public ResponseEntity<StockVoiture> getById(@PathVariable Long id) {
        return ResponseEntity.ok(stockVoituresService.getById(id));
    }

    @GetMapping(StockVoituresHttp.GET_BY_MARQUE_MODELE)
    public ResponseEntity<List<StockVoiture>> getByMarqueModele(@PathVariable Long marqueModeleId) {
        return ResponseEntity.ok(stockVoituresService.getByMarqueModele(marqueModeleId));
    }

    @GetMapping(StockVoituresHttp.GET_EN_STOCK)
    public ResponseEntity<List<StockVoiture>> getEnStock() {
        return ResponseEntity.ok(stockVoituresService.getEnStock());
    }

    @PutMapping(StockVoituresHttp.UPDATE)
    public ResponseEntity<StockVoiture> update(@PathVariable Long id, @RequestBody StockVoituresRequest dto) {
        return ResponseEntity.ok(stockVoituresService.update(id, dto));
    }

    @PatchMapping(StockVoituresHttp.UPDATE_QUANTITE)
    public ResponseEntity<StockVoiture> updateQuantite(
            @PathVariable Long id,
            @RequestParam Integer quantite
    ) {
        return ResponseEntity.ok(stockVoituresService.updateQuantite(id, quantite));
    }

    @DeleteMapping(StockVoituresHttp.DELETE)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        stockVoituresService.delete(id);
        return ResponseEntity.noContent().build();
    }

//    @GetMapping(StockVoituresHttp.GET_BY_FILTRES)
//    public ResponseEntity<List<StockVoitures>> getByFiltres(
//            @RequestParam(required = false) Integer anneeDeFabrication,
//            @RequestParam(required = false) String couleur,
//            @RequestParam(required = false) Integer nombrePortes,
//            @RequestParam(required = false) Integer nombreSieges,
//            @RequestParam(required = false) String moteur,
//            @RequestParam(required = false) Integer quantite,
//            @RequestParam(required = false) Long marqueModeleId
//    ) {
//        return ResponseEntity.ok(
//                stockVoituresService.getByFiltres(
//                        anneeDeFabrication, couleur, nombrePortes, nombreSieges, moteur, quantite, marqueModeleId
//                )
//        );
//    }
}