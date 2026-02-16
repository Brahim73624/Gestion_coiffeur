import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Prestation, PrestationService } from './prestation.service';

@Component({
  selector: 'app-prestations',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './prestations.component.html',
  styleUrl: './prestations.component.css'
})
export class PrestationsComponent implements OnInit {

  prestations: Prestation[] = [];

  newPrestation: Prestation = {
    libelle: '',
    duree: 0,
    tarif: 0
  };

  isLoading = false;
  errorMessage = '';

  constructor(private prestationService: PrestationService) {}

  ngOnInit(): void {
    this.loadPrestations();
  }

  loadPrestations(): void {
    this.isLoading = true;
    this.errorMessage = '';
    this.prestationService.getPrestations().subscribe({
      next: (data) => {
        this.prestations = data;
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Impossible de charger les prestations. Vérifiez que le backend est démarré.';
        this.isLoading = false;
      }
    });
  }

  addPrestation(): void {
    if (!this.newPrestation.libelle || this.newPrestation.duree <= 0 || this.newPrestation.tarif <= 0) {
      this.errorMessage = 'Libellé, durée et tarif sont obligatoires et doivent être valides.';
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.prestationService.addPrestation(this.newPrestation).subscribe({
      next: (created) => {
        this.prestations.push(created);
        this.newPrestation = { libelle: '', duree: 0, tarif: 0 };
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la création de la prestation.';
        this.isLoading = false;
      }
    });
  }

  deletePrestation(prestation: Prestation): void {
    if (!prestation.idPrestation) {
      return;
    }
    if (!confirm(`Supprimer la prestation "${prestation.libelle}" ?`)) {
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.prestationService.deletePrestation(prestation.idPrestation).subscribe({
      next: () => {
        this.prestations = this.prestations.filter(p => p.idPrestation !== prestation.idPrestation);
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la suppression de la prestation.';
        this.isLoading = false;
      }
    });
  }

}
