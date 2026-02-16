package com.coiffeur.controllers;

import com.coiffeur.entities.Prestation;
import com.coiffeur.services.PrestationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/prestations")
public class PrestationController {
    @Autowired
    private PrestationService service;

    @PostMapping
    public ResponseEntity<?> creerPrestation(@RequestBody Prestation prestation) {
        if (prestation == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Les données de la prestation sont requises");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Prestation savedPrestation = service.sauvegarderPrestation(prestation);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedPrestation);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la création de la prestation: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenirPrestation(@PathVariable Long id) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Prestation prestation = service.obtenirPrestation(id);
            if (prestation == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Prestation non trouvée");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(prestation);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la récupération de la prestation");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping
    public ResponseEntity<?> listerPrestations() {
        try {
            return ResponseEntity.ok(service.listerToutesLesPrestations());
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la récupération des prestations");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> mettreAJourPrestation(@PathVariable Long id, @RequestBody Prestation prestationUpdate) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Prestation updated = service.mettreAJourPrestation(id, prestationUpdate);
            if (updated == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Prestation non trouvée");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la mise à jour de la prestation");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerPrestation(@PathVariable Long id) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Prestation existing = service.obtenirPrestation(id);
            if (existing == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Prestation non trouvée");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }

            service.supprimerPrestation(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Prestation supprimée avec succès");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la suppression de la prestation");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
