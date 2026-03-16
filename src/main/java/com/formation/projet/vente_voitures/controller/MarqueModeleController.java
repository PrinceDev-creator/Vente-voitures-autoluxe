package com.formation.projet.vente_voitures.controller;

import com.formation.projet.vente_voitures.dto.MarqueModeleRequest;
import com.formation.projet.vente_voitures.entity.MarqueModele;
import com.formation.projet.vente_voitures.enums.TypeConsommation;
import com.formation.projet.vente_voitures.http.MarqueModeleHttp;
import com.formation.projet.vente_voitures.service.MarqueModeleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MarqueModeleController {

    private final MarqueModeleService marqueModeleService;

    public MarqueModeleController(MarqueModeleService marqueModeleService) {
        this.marqueModeleService = marqueModeleService;
    }

    @PostMapping(MarqueModeleHttp.CREATE)
    public ResponseEntity<MarqueModele> create(@RequestBody MarqueModeleRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(marqueModeleService.create(dto));
    }

    @GetMapping(MarqueModeleHttp.GET_ALL)
    public ResponseEntity<List<MarqueModele>> getAll() {
        return ResponseEntity.ok(marqueModeleService.getAll());
    }

    @GetMapping(MarqueModeleHttp.GET_BY_ID)
    public ResponseEntity<MarqueModele> getById(@PathVariable Long id) {
        return ResponseEntity.ok(marqueModeleService.getById(id));
    }

    @GetMapping(MarqueModeleHttp.GET_BY_MARQUE)
    public ResponseEntity<List<MarqueModele>> getByMarque(@PathVariable Long marqueId) {
        return ResponseEntity.ok(marqueModeleService.getByMarque(marqueId));
    }

    @GetMapping(MarqueModeleHttp.GET_BY_MODELE)
    public ResponseEntity<List<MarqueModele>> getByModele(@PathVariable Long modeleId) {
        return ResponseEntity.ok(marqueModeleService.getByModele(modeleId));
    }

    @GetMapping(MarqueModeleHttp.GET_BY_TYPE)
    public ResponseEntity<List<MarqueModele>> getByType(@PathVariable TypeConsommation type) {
        return ResponseEntity.ok(marqueModeleService.getByTypeConsommation(type));
    }

    @PutMapping(MarqueModeleHttp.UPDATE)
    public ResponseEntity<MarqueModele> update(@PathVariable Long id, @RequestBody MarqueModeleRequest dto) {
        return ResponseEntity.ok(marqueModeleService.update(id, dto));
    }

    @DeleteMapping(MarqueModeleHttp.DELETE)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        marqueModeleService.delete(id);
        return ResponseEntity.noContent().build();
    }

//    @GetMapping(MarqueModeleHttp.GET_BY_FILTRES)
//    public ResponseEntity<List<MarqueModele>> getByFiltres(
//            @RequestParam Long marqueId,              // ← required = true par défaut
//            @RequestParam Long modeleId,
//            @RequestParam TypeConsommation typeConsommation
//    ) {
//        return ResponseEntity.ok(
//                marqueModeleService.getByFiltres(marqueId, modeleId, typeConsommation)
//        );
//    }
}