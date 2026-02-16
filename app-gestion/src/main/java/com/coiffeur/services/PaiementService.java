package com.coiffeur.services;

import com.coiffeur.entities.Paiement;
import com.coiffeur.repositories.PaiementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service for managing Payment operations
 */
@Service
public class PaiementService {
    @Autowired
    private PaiementRepository paiementRepository;

    /**
     * Create or update a payment
     */
    public Paiement sauvegarderPaiement(Paiement paiement) {
        if (paiement == null) {
            throw new IllegalArgumentException("Le paiement ne peut pas être null");
        }
        return paiementRepository.save(paiement);
    }

    /**
     * Get a payment by ID
     */
    public Paiement obtenirPaiement(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du paiement doit être positif");
        }
        return paiementRepository.findById(id).orElse(null);
    }

    /**
     * List all payments
     */
    public List<Paiement> listerTousLesPaiements() {
        return paiementRepository.findAll();
    }

    /**
     * Delete a payment
     */
    public void supprimerPaiement(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du paiement doit être positif");
        }
        paiementRepository.deleteById(id);
    }

    /**
     * Update an existing payment
     */
    public Paiement mettreAJourPaiement(Long id, Paiement paiementUpdate) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du paiement doit être positif");
        }
        if (paiementUpdate == null) {
            throw new IllegalArgumentException("Les données du paiement ne peuvent pas être null");
        }

        Paiement existingPaiement = paiementRepository.findById(id).orElse(null);
        if (existingPaiement == null) {
            return null;
        }

        if (paiementUpdate.getDatePaiement() != null) existingPaiement.setDatePaiement(paiementUpdate.getDatePaiement());
        if (paiementUpdate.getMontant() > 0) existingPaiement.setMontant(paiementUpdate.getMontant());
        if (paiementUpdate.getModePaiement() != null) existingPaiement.setModePaiement(paiementUpdate.getModePaiement());

        return paiementRepository.save(existingPaiement);
    }
}
