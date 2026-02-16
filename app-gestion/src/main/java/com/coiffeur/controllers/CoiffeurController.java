package com.coiffeur.controllers;

import com.coiffeur.entities.Coiffeur;
import com.coiffeur.services.CoiffeurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/coiffeurs")
public class CoiffeurController {
    @Autowired
    private CoiffeurService service;

    @PostMapping
    public ResponseEntity<?> creerCoiffeur(@RequestBody Coiffeur coiffeur) {
        if (coiffeur == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Les données du coiffeur sont requises");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Coiffeur savedCoiffeur = service.sauvegarderCoiffeur(coiffeur);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCoiffeur);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la création du coiffeur: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenirCoiffeur(@PathVariable Long id) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Coiffeur coiffeur = service.obtenirCoiffeur(id);
            if (coiffeur == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Coiffeur non trouvé");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(coiffeur);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la récupération du coiffeur");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping
    public ResponseEntity<?> listerCoiffeurs() {
        try {
            return ResponseEntity.ok(service.listerTousLesCoiffeurs());
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la récupération des coiffeurs");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> mettreAJourCoiffeur(@PathVariable Long id, @RequestBody Coiffeur coiffeurUpdate) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Coiffeur updated = service.mettreAJourCoiffeur(id, coiffeurUpdate);
            if (updated == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Coiffeur non trouvé");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la mise à jour du coiffeur");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerCoiffeur(@PathVariable Long id) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Coiffeur existing = service.obtenirCoiffeur(id);
            if (existing == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Coiffeur non trouvé");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }

            service.supprimerCoiffeur(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Coiffeur supprimé avec succès");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la suppression du coiffeur");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
