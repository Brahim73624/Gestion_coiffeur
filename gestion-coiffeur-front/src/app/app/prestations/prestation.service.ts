import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Prestation {
  idPrestation?: number;
  libelle: string;
  duree: number;
  tarif: number;
}

@Injectable({
  providedIn: 'root'
})
export class PrestationService {

  private apiUrl = 'http://localhost:8081/api/prestations';

  constructor(private http: HttpClient) {}

  getPrestations(): Observable<Prestation[]> {
    return this.http.get<Prestation[]>(this.apiUrl);
  }

  addPrestation(prestation: Prestation): Observable<Prestation> {
    return this.http.post<Prestation>(this.apiUrl, prestation);
  }

  deletePrestation(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}


