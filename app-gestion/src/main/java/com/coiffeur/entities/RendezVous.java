package com.coiffeur.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
public class RendezVous {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRdv;

    private LocalDate dateRdv;
    private LocalTime heureRdv;
    private String statut;
    private String typeLieu;
    private String adresseDomicile;

    @ManyToOne
    @JoinColumn(name = "idClient")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "idCoiffeur")
    private Coiffeur coiffeur;

    @ManyToMany
    @JoinTable(
        name = "rendezvous_prestation",
        joinColumns = @JoinColumn(name = "idRdv"),
        inverseJoinColumns = @JoinColumn(name = "idPrestation")
    )
    private List<Prestation> prestations;

    @OneToOne(mappedBy = "rendezVous")
    private Paiement paiement;

    public RendezVous() {}

    public RendezVous(LocalDate dateRdv, LocalTime heureRdv, Client client, Coiffeur coiffeur) {
        this.dateRdv = dateRdv;
        this.heureRdv = heureRdv;
        this.client = client;
        this.coiffeur = coiffeur;
        this.statut = "CONFIRMÉ";
    }

    public Long getIdRdv() { return idRdv; }
    public void setIdRdv(Long idRdv) { this.idRdv = idRdv; }

    public LocalDate getDateRdv() { return dateRdv; }
    public void setDateRdv(LocalDate dateRdv) { this.dateRdv = dateRdv; }

    public LocalTime getHeureRdv() { return heureRdv; }
    public void setHeureRdv(LocalTime heureRdv) { this.heureRdv = heureRdv; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getTypeLieu() { return typeLieu; }
    public void setTypeLieu(String typeLieu) { this.typeLieu = typeLieu; }

    public String getAdresseDomicile() { return adresseDomicile; }
    public void setAdresseDomicile(String adresseDomicile) { this.adresseDomicile = adresseDomicile; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public Coiffeur getCoiffeur() { return coiffeur; }
    public void setCoiffeur(Coiffeur coiffeur) { this.coiffeur = coiffeur; }

    public List<Prestation> getPrestations() { return prestations; }
    public void setPrestations(List<Prestation> prestations) { this.prestations = prestations; }

    public Paiement getPaiement() { return paiement; }
    public void setPaiement(Paiement paiement) { this.paiement = paiement; }

    @Override
    public String toString() {
        return "RendezVous{" +
                "idRdv=" + idRdv +
                ", dateRdv=" + dateRdv +
                ", heureRdv=" + heureRdv +
                ", statut='" + statut + '\'' +
                ", typeLieu='" + typeLieu + '\'' +
                ", adresseDomicile='" + adresseDomicile + '\'' +
                '}';
    }
}
