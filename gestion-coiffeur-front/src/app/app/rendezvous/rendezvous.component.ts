import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RendezVous, RendezvousService } from './rendezvous.service';

@Component({
  selector: 'app-rendezvous',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './rendezvous.component.html',
  styleUrl: './rendezvous.component.css'
})
export class RendezvousComponent implements OnInit {

  rendezvousList: RendezVous[] = [];

  newRdv = {
    dateRdv: '',
    heureRdv: '',
    clientId: null as number | null,
    coiffeurId: null as number | null,
    typeLieu: 'SALON',
    adresseDomicile: ''
  };

  isLoading = false;
  errorMessage = '';

  constructor(private rdvService: RendezvousService) {}

  ngOnInit(): void {
    this.loadRendezvous();
  }

  loadRendezvous(): void {
    this.isLoading = true;
    this.errorMessage = '';
    this.rdvService.getRendezvous().subscribe({
      next: (data) => {
        this.rendezvousList = data;
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Impossible de charger les rendez-vous. Vérifiez que le backend est démarré.';
        this.isLoading = false;
      }
    });
  }

  addRendezvous(): void {
    if (!this.newRdv.dateRdv || !this.newRdv.heureRdv || !this.newRdv.clientId || !this.newRdv.coiffeurId) {
      this.errorMessage = 'Date, heure, client et coiffeur sont obligatoires.';
      return;
    }

    const payload: RendezVous = {
      dateRdv: this.newRdv.dateRdv,
      heureRdv: this.newRdv.heureRdv,
      typeLieu: this.newRdv.typeLieu,
      adresseDomicile: this.newRdv.adresseDomicile,
      client: { idClient: this.newRdv.clientId },
      coiffeur: { idCoiffeur: this.newRdv.coiffeurId }
    };

    this.isLoading = true;
    this.errorMessage = '';
    this.rdvService.addRendezvous(payload).subscribe({
      next: (created) => {
        this.rendezvousList.push(created);
        this.newRdv = {
          dateRdv: '',
          heureRdv: '',
          clientId: null,
          coiffeurId: null,
          typeLieu: 'SALON',
          adresseDomicile: ''
        };
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la création du rendez-vous.';
        this.isLoading = false;
      }
    });
  }

  deleteRendezvous(rdv: RendezVous): void {
    if (!rdv.idRdv) {
      return;
    }
    if (!confirm(`Supprimer le rendez-vous #${rdv.idRdv} ?`)) {
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.rdvService.deleteRendezvous(rdv.idRdv).subscribe({
      next: () => {
        this.rendezvousList = this.rendezvousList.filter(r => r.idRdv !== rdv.idRdv);
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la suppression du rendez-vous.';
        this.isLoading = false;
      }
    });
  }

}
