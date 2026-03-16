package com.formation.projet.vente_voitures.controller;

import com.formation.projet.vente_voitures.dto.ModeleRequest;
import com.formation.projet.vente_voitures.entity.Modele;
import com.formation.projet.vente_voitures.http.ModeleHttp;
import com.formation.projet.vente_voitures.service.ModeleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ModeleController {

    private final ModeleService modeleService;

    public ModeleController(ModeleService modeleService) {
        this.modeleService = modeleService;
    }

    @PostMapping(ModeleHttp.CREATE)
    public ResponseEntity<Modele> create(@RequestBody ModeleRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(modeleService.create(dto));
    }

    @GetMapping(ModeleHttp.GET_ALL)
    public ResponseEntity<List<Modele>> getAll() {
        return ResponseEntity.ok(modeleService.getAll());
    }

    @GetMapping(ModeleHttp.GET_BY_ID)
    public ResponseEntity<Modele> getById(@PathVariable Long id) {
        return ResponseEntity.ok(modeleService.getById(id));
    }

    @PutMapping(ModeleHttp.UPDATE)
    public ResponseEntity<Modele> update(@PathVariable Long id, @RequestBody ModeleRequest dto) {
        return ResponseEntity.ok(modeleService.update(id, dto));
    }

    @DeleteMapping(ModeleHttp.DELETE)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        modeleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}