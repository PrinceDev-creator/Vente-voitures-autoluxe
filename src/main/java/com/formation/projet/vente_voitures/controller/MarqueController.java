package com.formation.projet.vente_voitures.controller;

import com.formation.projet.vente_voitures.dto.MarqueRequest;
import com.formation.projet.vente_voitures.entity.Marque;
import com.formation.projet.vente_voitures.http.MarqueHttp;
import com.formation.projet.vente_voitures.service.MarqueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MarqueController {

    private final MarqueService marqueService;

    public MarqueController(MarqueService marqueService) {
        this.marqueService = marqueService;
    }

    @PostMapping(MarqueHttp.CREATE)
    public ResponseEntity<Marque> create(@RequestBody MarqueRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(marqueService.create(dto));
    }

    @GetMapping(MarqueHttp.GET_ALL)
    public ResponseEntity<List<Marque>> getAll() {
        return ResponseEntity.ok(marqueService.getAll());
    }

    @GetMapping(MarqueHttp.GET_BY_ID)
    public ResponseEntity<Marque> getById(@PathVariable Long id) {
        return ResponseEntity.ok(marqueService.getById(id));
    }

    @PutMapping(MarqueHttp.UPDATE)
    public ResponseEntity<Marque> update(@PathVariable Long id, @RequestBody MarqueRequest dto) {
        return ResponseEntity.ok(marqueService.update(id, dto));
    }

    @DeleteMapping(MarqueHttp.DELETE)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        marqueService.delete(id);
        return ResponseEntity.noContent().build();
    }
}