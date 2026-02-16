import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Coiffeur {
  idCoiffeur?: number;
  nom: string;
  prenom: string;
  telephone: string;
  specialite: string;
}

@Injectable({
  providedIn: 'root'
})
export class CoiffeurService {

  private apiUrl = 'http://localhost:8081/api/coiffeurs';

  constructor(private http: HttpClient) {}

  getCoiffeurs(): Observable<Coiffeur[]> {
    return this.http.get<Coiffeur[]>(this.apiUrl);
  }

  addCoiffeur(coiffeur: Coiffeur): Observable<Coiffeur> {
    return this.http.post<Coiffeur>(this.apiUrl, coiffeur);
  }

  deleteCoiffeur(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}


