import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Coiffeur, CoiffeurService } from './coiffeur.service';

@Component({
  selector: 'app-coiffeur',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './coiffeur.component.html',
  styleUrl: './coiffeur.component.css'
})
export class CoiffeurComponent implements OnInit {

  coiffeurs: Coiffeur[] = [];

  newCoiffeur: Coiffeur = {
    nom: '',
    prenom: '',
    telephone: '',
    specialite: ''
  };

  isLoading = false;
  errorMessage = '';

  constructor(private coiffeurService: CoiffeurService) {}

  ngOnInit(): void {
    this.loadCoiffeurs();
  }

  loadCoiffeurs(): void {
    this.isLoading = true;
    this.errorMessage = '';
    this.coiffeurService.getCoiffeurs().subscribe({
      next: (data) => {
        this.coiffeurs = data;
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Impossible de charger les coiffeurs. Vérifiez que le backend est démarré.';
        this.isLoading = false;
      }
    });
  }

  addCoiffeur(): void {
    if (!this.newCoiffeur.nom || !this.newCoiffeur.prenom || !this.newCoiffeur.telephone) {
      this.errorMessage = 'Nom, prénom et téléphone sont obligatoires.';
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.coiffeurService.addCoiffeur(this.newCoiffeur).subscribe({
      next: (created) => {
        this.coiffeurs.push(created);
        this.newCoiffeur = { nom: '', prenom: '', telephone: '', specialite: '' };
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la création du coiffeur.';
        this.isLoading = false;
      }
    });
  }

  deleteCoiffeur(coiffeur: Coiffeur): void {
    if (!coiffeur.idCoiffeur) {
      return;
    }
    if (!confirm(`Supprimer le coiffeur ${coiffeur.prenom} ${coiffeur.nom} ?`)) {
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.coiffeurService.deleteCoiffeur(coiffeur.idCoiffeur).subscribe({
      next: () => {
        this.coiffeurs = this.coiffeurs.filter(c => c.idCoiffeur !== coiffeur.idCoiffeur);
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la suppression du coiffeur.';
        this.isLoading = false;
      }
    });
  }

}
