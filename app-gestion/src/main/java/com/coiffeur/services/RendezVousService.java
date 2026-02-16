package com.coiffeur.services;

import com.coiffeur.entities.RendezVous;
import com.coiffeur.repositories.RendezVousRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class RendezVousService {
    @Autowired
    private RendezVousRepository rendezVousRepository;

    /**
     * Vérifie si un coiffeur est disponible à une date et heure donnée
     * @param idCoiffeur ID du coiffeur
     * @param date Date du rendez-vous
     * @param heure Heure du rendez-vous
     * @return true si disponible, false sinon
     */
    public boolean peutPrendreRdv(Long idCoiffeur, LocalDate date, LocalTime heure) {
        if (idCoiffeur == null || date == null || heure == null) {
            throw new IllegalArgumentException("L'ID du coiffeur, la date et l'heure ne peuvent pas être null");
        }

        return rendezVousRepository.findAll().stream()
            .filter(r -> r.getCoiffeur() != null && r.getDateRdv() != null && r.getHeureRdv() != null)
            .noneMatch(r -> r.getCoiffeur().getIdCoiffeur().equals(idCoiffeur) &&
                            r.getDateRdv().equals(date) &&
                            r.getHeureRdv().equals(heure));
    }

    /**
     * Sauvegarde un rendez-vous
     * @param rdv Rendez-vous à sauvegarder
     * @return Rendez-vous sauvegardé
     */
    public RendezVous sauvegarderRdv(RendezVous rdv) {
        if (rdv == null) {
            throw new IllegalArgumentException("Le rendez-vous ne peut pas être null");
        }
        return rendezVousRepository.save(rdv);
    }

    /**
     * Obtient un rendez-vous par son ID
     * @param id ID du rendez-vous
     * @return Rendez-vous trouvé ou null
     */
    public RendezVous obtenirRdv(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du rendez-vous doit être positif");
        }
        return rendezVousRepository.findById(id).orElse(null);
    }

    /**
     * Liste tous les rendez-vous
     * @return Liste de tous les rendez-vous
     */
    public List<RendezVous> listerTousLesRdv() {
        return rendezVousRepository.findAll();
    }

    /**
     * Supprime un rendez-vous par son ID
     * @param id ID du rendez-vous à supprimer
     */
    public void supprimerRdv(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du rendez-vous doit être positif");
        }
        rendezVousRepository.deleteById(id);
    }

    /**
     * Met à jour un rendez-vous existant
     * @param id ID du rendez-vous
     * @param rdvUpdate Nouvelles données du rendez-vous
     * @return Rendez-vous mis à jour
     */
    public RendezVous mettreAJourRdv(Long id, RendezVous rdvUpdate) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du rendez-vous doit être positif");
        }
        if (rdvUpdate == null) {
            throw new IllegalArgumentException("Les données du rendez-vous ne peuvent pas être null");
        }

        RendezVous existingRdv = rendezVousRepository.findById(id).orElse(null);
        if (existingRdv == null) {
            return null;
        }

        // Mise à jour des champs
        if (rdvUpdate.getDateRdv() != null) {
            existingRdv.setDateRdv(rdvUpdate.getDateRdv());
        }
        if (rdvUpdate.getHeureRdv() != null) {
            existingRdv.setHeureRdv(rdvUpdate.getHeureRdv());
        }
        if (rdvUpdate.getStatut() != null) {
            existingRdv.setStatut(rdvUpdate.getStatut());
        }
        if (rdvUpdate.getTypeLieu() != null) {
            existingRdv.setTypeLieu(rdvUpdate.getTypeLieu());
        }
        if (rdvUpdate.getAdresseDomicile() != null) {
            existingRdv.setAdresseDomicile(rdvUpdate.getAdresseDomicile());
        }
        if (rdvUpdate.getClient() != null) {
            existingRdv.setClient(rdvUpdate.getClient());
        }
        if (rdvUpdate.getCoiffeur() != null) {
            existingRdv.setCoiffeur(rdvUpdate.getCoiffeur());
        }
        if (rdvUpdate.getPrestations() != null) {
            existingRdv.setPrestations(rdvUpdate.getPrestations());
        }

        return rendezVousRepository.save(existingRdv);
    }
}
