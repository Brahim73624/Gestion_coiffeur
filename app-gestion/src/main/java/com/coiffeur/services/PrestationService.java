package com.coiffeur.services;

import com.coiffeur.entities.Prestation;
import com.coiffeur.repositories.PrestationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service for managing Services (Prestation) operations
 */
@Service
public class PrestationService {
    @Autowired
    private PrestationRepository prestationRepository;

    /**
     * Create or update a service
     */
    public Prestation sauvegarderPrestation(Prestation prestation) {
        if (prestation == null) {
            throw new IllegalArgumentException("La prestation ne peut pas être null");
        }
        return prestationRepository.save(prestation);
    }

    /**
     * Get a service by ID
     */
    public Prestation obtenirPrestation(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID de la prestation doit être positif");
        }
        return prestationRepository.findById(id).orElse(null);
    }

    /**
     * List all services
     */
    public List<Prestation> listerToutesLesPrestations() {
        return prestationRepository.findAll();
    }

    /**
     * Delete a service
     */
    public void supprimerPrestation(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID de la prestation doit être positif");
        }
        prestationRepository.deleteById(id);
    }

    /**
     * Update an existing service
     */
    public Prestation mettreAJourPrestation(Long id, Prestation prestationUpdate) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID de la prestation doit être positif");
        }
        if (prestationUpdate == null) {
            throw new IllegalArgumentException("Les données de la prestation ne peuvent pas être null");
        }

        Prestation existingPrestation = prestationRepository.findById(id).orElse(null);
        if (existingPrestation == null) {
            return null;
        }

        if (prestationUpdate.getLibelle() != null) existingPrestation.setLibelle(prestationUpdate.getLibelle());
        if (prestationUpdate.getDuree() > 0) existingPrestation.setDuree(prestationUpdate.getDuree());
        if (prestationUpdate.getTarif() > 0) existingPrestation.setTarif(prestationUpdate.getTarif());

        return prestationRepository.save(existingPrestation);
    }
}
