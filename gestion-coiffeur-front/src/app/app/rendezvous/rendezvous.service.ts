import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface RendezVous {
  idRdv?: number;
  dateRdv: string;
  heureRdv: string;
  typeLieu?: string;
  adresseDomicile?: string;
  client: { idClient: number };
  coiffeur: { idCoiffeur: number };
}

@Injectable({
  providedIn: 'root'
})
export class RendezvousService {

  private apiUrl = 'http://localhost:8081/api/rendezvous';

  constructor(private http: HttpClient) {}

  getRendezvous(): Observable<RendezVous[]> {
    return this.http.get<RendezVous[]>(this.apiUrl);
  }

  addRendezvous(rdv: RendezVous): Observable<RendezVous> {
    return this.http.post<RendezVous>(this.apiUrl, rdv);
  }

  deleteRendezvous(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}


