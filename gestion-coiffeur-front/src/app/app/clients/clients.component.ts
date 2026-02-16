import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Client, ClientService } from './client.service';

@Component({
  selector: 'app-clients',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './clients.component.html',
  styleUrl: './clients.component.css'
})
export class ClientsComponent implements OnInit {

  clients: Client[] = [];

  // modèle pour le formulaire d'ajout
  newClient: Client = {
    nom: '',
    prenom: '',
    telephone: '',
    email: '',
    adresse: ''
  };

  isLoading = false;
  errorMessage = '';

  constructor(private clientService: ClientService) {}

  ngOnInit(): void {
    this.loadClients();
  }

  loadClients(): void {
    this.isLoading = true;
    this.errorMessage = '';
    this.clientService.getClients().subscribe({
      next: (data) => {
        this.clients = data;
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Impossible de charger les clients. Vérifiez que le backend est démarré.';
        this.isLoading = false;
      }
    });
  }

  addClient(): void {
    if (!this.newClient.nom || !this.newClient.prenom || !this.newClient.telephone) {
      this.errorMessage = 'Nom, prénom et téléphone sont obligatoires.';
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.clientService.addClient(this.newClient).subscribe({
      next: (created) => {
        this.clients.push(created);
        this.newClient = { nom: '', prenom: '', telephone: '', email: '', adresse: '' };
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la création du client.';
        this.isLoading = false;
      }
    });
  }

  deleteClient(client: Client): void {
    if (!client.idClient) {
      return;
    }
    if (!confirm(`Supprimer le client ${client.prenom} ${client.nom} ?`)) {
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.clientService.deleteClient(client.idClient).subscribe({
      next: () => {
        this.clients = this.clients.filter(c => c.idClient !== client.idClient);
        this.isLoading = false;
      },
      error: () => {
        this.errorMessage = 'Erreur lors de la suppression du client.';
        this.isLoading = false;
      }
    });
  }

}
