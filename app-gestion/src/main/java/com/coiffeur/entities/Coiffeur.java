package com.coiffeur.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Coiffeur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCoiffeur;

    private String nom;
    private String prenom;
    private String telephone;
    private String specialite;

    @OneToMany(mappedBy = "coiffeur")
    private List<RendezVous> rendezVous;

    public Coiffeur() {}

    public Coiffeur(String nom, String prenom, String telephone, String specialite) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.specialite = specialite;
    }

    public Long getIdCoiffeur() { return idCoiffeur; }
    public void setIdCoiffeur(Long idCoiffeur) { this.idCoiffeur = idCoiffeur; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public List<RendezVous> getRendezVous() { return rendezVous; }
    public void setRendezVous(List<RendezVous> rendezVous) { this.rendezVous = rendezVous; }

    @Override
    public String toString() {
        return "Coiffeur{" +
                "idCoiffeur=" + idCoiffeur +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", telephone='" + telephone + '\'' +
                ", specialite='" + specialite + '\'' +
                '}';
    }
}
