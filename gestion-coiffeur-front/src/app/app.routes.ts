import { Routes } from '@angular/router';

import { ClientsComponent } from './app/clients/clients.component';
import { RendezvousComponent } from './app/rendezvous/rendezvous.component';
import { PrestationsComponent } from './app/prestations/prestations.component';
import { PaiementComponent } from './app/paiement/paiement.component';
import { CoiffeurComponent } from './app/coiffeur/coiffeur.component';

export const routes: Routes = [
  { path: 'clients', component: ClientsComponent },
  { path: 'rendezvous', component: RendezvousComponent },
  { path: 'prestations', component: PrestationsComponent },
  { path: 'paiement', component: PaiementComponent },
  { path: 'coiffeur', component: CoiffeurComponent },
  { path: '', redirectTo: 'clients', pathMatch: 'full' }
];
