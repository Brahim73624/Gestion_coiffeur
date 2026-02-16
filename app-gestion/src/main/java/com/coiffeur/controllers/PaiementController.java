package com.coiffeur.controllers;

import com.coiffeur.entities.Paiement;
import com.coiffeur.services.PaiementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/paiements")
public class PaiementController {
    @Autowired
    private PaiementService service;

    @PostMapping
    public ResponseEntity<?> creerPaiement(@RequestBody Paiement paiement) {
        if (paiement == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Les données du paiement sont requises");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Paiement savedPaiement = service.sauvegarderPaiement(paiement);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedPaiement);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la création du paiement: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenirPaiement(@PathVariable Long id) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Paiement paiement = service.obtenirPaiement(id);
            if (paiement == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Paiement non trouvé");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(paiement);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la récupération du paiement");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping
    public ResponseEntity<?> listerPaiements() {
        try {
            return ResponseEntity.ok(service.listerTousLesPaiements());
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la récupération des paiements");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> mettreAJourPaiement(@PathVariable Long id, @RequestBody Paiement paiementUpdate) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Paiement updated = service.mettreAJourPaiement(id, paiementUpdate);
            if (updated == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Paiement non trouvé");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la mise à jour du paiement");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerPaiement(@PathVariable Long id) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Paiement existing = service.obtenirPaiement(id);
            if (existing == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Paiement non trouvé");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }

            service.supprimerPaiement(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Paiement supprimé avec succès");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la suppression du paiement");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
