package com.coiffeur.controllers;

import com.coiffeur.entities.RendezVous;
import com.coiffeur.services.RendezVousService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/rendezvous")
public class RendezVousController {
    @Autowired
    private RendezVousService service;

    @PostMapping
    public ResponseEntity<?> creerRdv(@RequestBody RendezVous rdv) {
        // Validation: Check if rdv is null
        if (rdv == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Les données du rendez-vous sont requises");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        // Validation: Check if client and coiffeur are set
        if (rdv.getClient() == null || rdv.getClient().getIdClient() == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Le client est requis");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        if (rdv.getCoiffeur() == null || rdv.getCoiffeur().getIdCoiffeur() == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Le coiffeur est requis");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        // Validation: Check if date and time are set
        if (rdv.getDateRdv() == null || rdv.getHeureRdv() == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "La date et l'heure du rendez-vous sont requises");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        // Check if hairdresser is available
        if (!service.peutPrendreRdv(rdv.getCoiffeur().getIdCoiffeur(), rdv.getDateRdv(), rdv.getHeureRdv())) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Le coiffeur est déjà occupé à cette date et heure");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        }

        try {
            RendezVous savedRdv = service.sauvegarderRdv(rdv);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedRdv);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la création du rendez-vous: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenirRdv(@PathVariable Long id) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        RendezVous rdv = service.obtenirRdv(id);
        if (rdv == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Rendez-vous non trouvé");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
        return ResponseEntity.ok(rdv);
    }

    @GetMapping
    public ResponseEntity<?> listerRdv() {
        try {
            return ResponseEntity.ok(service.listerTousLesRdv());
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la récupération des rendez-vous");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerRdv(@PathVariable Long id) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            RendezVous rdv = service.obtenirRdv(id);
            if (rdv == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Rendez-vous non trouvé");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }

            service.supprimerRdv(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Rendez-vous supprimé avec succès");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la suppression du rendez-vous");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> mettreAJourRdv(@PathVariable Long id, @RequestBody RendezVous rdvUpdate) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            RendezVous existingRdv = service.obtenirRdv(id);
            if (existingRdv == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Rendez-vous non trouvé");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }

            RendezVous updatedRdv = service.mettreAJourRdv(id, rdvUpdate);
            return ResponseEntity.ok(updatedRdv);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la mise à jour du rendez-vous: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
