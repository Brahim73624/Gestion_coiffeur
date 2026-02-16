package com.coiffeur.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Prestation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPrestation;

    private String libelle;
    private int duree;
    private double tarif;

    @ManyToMany(mappedBy = "prestations")
    private List<RendezVous> rendezVous;

    public Prestation() {}

    public Prestation(String libelle, int duree, double tarif) {
        this.libelle = libelle;
        this.duree = duree;
        this.tarif = tarif;
    }

    public Long getIdPrestation() { return idPrestation; }
    public void setIdPrestation(Long idPrestation) { this.idPrestation = idPrestation; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public int getDuree() { return duree; }
    public void setDuree(int duree) { this.duree = duree; }

    public double getTarif() { return tarif; }
    public void setTarif(double tarif) { this.tarif = tarif; }

    public List<RendezVous> getRendezVous() { return rendezVous; }
    public void setRendezVous(List<RendezVous> rendezVous) { this.rendezVous = rendezVous; }

    @Override
    public String toString() {
        return "Prestation{" +
                "idPrestation=" + idPrestation +
                ", libelle='" + libelle + '\'' +
                ", duree=" + duree +
                ", tarif=" + tarif +
                '}';
    }
}
