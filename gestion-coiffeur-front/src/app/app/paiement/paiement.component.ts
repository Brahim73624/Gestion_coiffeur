import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Paiement, PaiementService } from './paiement.service';

@Component({
  selector: 'app-paiement',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './paiement.component.html',
  styleUrl: './paiement.component.css'
})
export class PaiementComponent implements OnInit {

  paiements: Paiement[] = [];

  newPaiement = {
    datePaiement: '',
    montant: 0,
    modePaiement: '',
    idRdv: null as number | null
  };

  isLoading = false;
  errorMessage = '';

  constructor(private paiementService: PaiementService) {}

  ngOnInit(): void {
    this.loadPaiements();
  }

  loadPaiements(): void {
    this.isLoading = true;
    this.errorMessage = '';
    this.paiementService.getPaiements().subscribe({
      next: (data) => {
        this.paiements = data;
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Impossible de charger les paiements. Vérifiez que le backend est démarré.';
        this.isLoading = false;
      }
    });
  }

  addPaiement(): void {
    if (!this.newPaiement.datePaiement || !this.newPaiement.modePaiement || !this.newPaiement.idRdv || this.newPaiement.montant <= 0) {
      this.errorMessage = 'Date, montant, mode de paiement et ID du rendez-vous sont obligatoires.';
      return;
    }

    const payload: Paiement = {
      datePaiement: this.newPaiement.datePaiement,
      montant: this.newPaiement.montant,
      modePaiement: this.newPaiement.modePaiement,
      rendezVous: { idRdv: this.newPaiement.idRdv }
    };

    this.isLoading = true;
    this.errorMessage = '';
    this.paiementService.addPaiement(payload).subscribe({
      next: (created) => {
        this.paiements.push(created);
        this.newPaiement = {
          datePaiement: '',
          montant: 0,
          modePaiement: '',
          idRdv: null
        };
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la création du paiement.';
        this.isLoading = false;
      }
    });
  }

  deletePaiement(p: Paiement): void {
    if (!p.idPaiement) {
      return;
    }
    if (!confirm(`Supprimer le paiement #${p.idPaiement} ?`)) {
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.paiementService.deletePaiement(p.idPaiement).subscribe({
      next: () => {
        this.paiements = this.paiements.filter(x => x.idPaiement !== p.idPaiement);
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la suppression du paiement.';
        this.isLoading = false;
      }
    });
  }

}
