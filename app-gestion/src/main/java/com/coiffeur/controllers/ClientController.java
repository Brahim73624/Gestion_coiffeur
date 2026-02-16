package com.coiffeur.controllers;

import com.coiffeur.entities.Client;
import com.coiffeur.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/clients")
public class ClientController {
    @Autowired
    private ClientService service;

    @PostMapping
    public ResponseEntity<?> creerClient(@RequestBody Client client) {
        if (client == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Les données du client sont requises");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Client savedClient = service.sauvegarderClient(client);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedClient);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la création du client: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenirClient(@PathVariable Long id) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Client client = service.obtenirClient(id);
            if (client == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Client non trouvé");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(client);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la récupération du client");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping
    public ResponseEntity<?> listerClients() {
        try {
            return ResponseEntity.ok(service.listerTousLesClients());
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la récupération des clients");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> mettreAJourClient(@PathVariable Long id, @RequestBody Client clientUpdate) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Client updated = service.mettreAJourClient(id, clientUpdate);
            if (updated == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Client non trouvé");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la mise à jour du client");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerClient(@PathVariable Long id) {
        if (id == null || id <= 0) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "ID invalide");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        try {
            Client existing = service.obtenirClient(id);
            if (existing == null) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Client non trouvé");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }

            service.supprimerClient(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Client supprimé avec succès");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur lors de la suppression du client");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
