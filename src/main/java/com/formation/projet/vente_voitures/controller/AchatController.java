package com.formation.projet.vente_voitures.controller;

import com.formation.projet.vente_voitures.dto.AchatRequest;
import com.formation.projet.vente_voitures.entity.Achat;
import com.formation.projet.vente_voitures.http.AchatHttp;
import com.formation.projet.vente_voitures.service.AchatService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AchatController {

    private final AchatService achatService;

    public AchatController(AchatService achatService) {
        this.achatService = achatService;
    }

    @PostMapping(AchatHttp.BUYING)
    public ResponseEntity<Achat> buying(
            HttpServletRequest request,
            @RequestBody AchatRequest dto
    ) {
        // ✅ Cast en String + parenthèses correctes
        Long clientIdFound = Long.valueOf((String) request.getAttribute("utilisateurId"));

        System.out.println("utilisateurId: " + clientIdFound + " type: " + clientIdFound.getClass().getName());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(achatService.buying(clientIdFound, dto));
    }
}