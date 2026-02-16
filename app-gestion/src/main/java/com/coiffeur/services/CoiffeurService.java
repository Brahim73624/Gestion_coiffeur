package com.coiffeur.services;

import com.coiffeur.entities.Coiffeur;
import com.coiffeur.repositories.CoiffeurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service for managing Coiffeur operations
 */
@Service
public class CoiffeurService {
    @Autowired
    private CoiffeurRepository coiffeurRepository;

    /**
     * Create or update a hairdresser
     */
    public Coiffeur sauvegarderCoiffeur(Coiffeur coiffeur) {
        if (coiffeur == null) {
            throw new IllegalArgumentException("Le coiffeur ne peut pas être null");
        }
        return coiffeurRepository.save(coiffeur);
    }

    /**
     * Get a hairdresser by ID
     */
    public Coiffeur obtenirCoiffeur(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du coiffeur doit être positif");
        }
        return coiffeurRepository.findById(id).orElse(null);
    }

    /**
     * List all hairdressers
     */
    public List<Coiffeur> listerTousLesCoiffeurs() {
        return coiffeurRepository.findAll();
    }

    /**
     * Delete a hairdresser
     */
    public void supprimerCoiffeur(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du coiffeur doit être positif");
        }
        coiffeurRepository.deleteById(id);
    }

    /**
     * Update an existing hairdresser
     */
    public Coiffeur mettreAJourCoiffeur(Long id, Coiffeur coiffeurUpdate) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du coiffeur doit être positif");
        }
        if (coiffeurUpdate == null) {
            throw new IllegalArgumentException("Les données du coiffeur ne peuvent pas être null");
        }

        Coiffeur existingCoiffeur = coiffeurRepository.findById(id).orElse(null);
        if (existingCoiffeur == null) {
            return null;
        }

        if (coiffeurUpdate.getNom() != null) existingCoiffeur.setNom(coiffeurUpdate.getNom());
        if (coiffeurUpdate.getPrenom() != null) existingCoiffeur.setPrenom(coiffeurUpdate.getPrenom());
        if (coiffeurUpdate.getTelephone() != null) existingCoiffeur.setTelephone(coiffeurUpdate.getTelephone());
        if (coiffeurUpdate.getSpecialite() != null) existingCoiffeur.setSpecialite(coiffeurUpdate.getSpecialite());

        return coiffeurRepository.save(existingCoiffeur);
    }
}
