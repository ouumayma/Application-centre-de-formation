// src/app/services/groupe.service.ts
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Groupe } from 'src/Models/Groupe';

@Injectable({
  providedIn: 'root'
})
export class GroupeService {
  
  private api = "http://localhost:8080/api/groupes";

  constructor(private http: HttpClient) { }

  // Récupérer tous les groupes
  getAll(): Observable<Groupe[]> {
    return this.http.get<Groupe[]>(this.api);
  }

  // Récupérer un groupe par ID
  getById(id: number): Observable<Groupe> {
    return this.http.get<Groupe>(`${this.api}/${id}`);
  }

  // Récupérer un groupe par code (bonus utile pour les groupes)
  getByCode(code: string): Observable<Groupe> {
    return this.http.get<Groupe>(`${this.api}/code/${code}`);
  }

  // Créer un nouveau groupe
  create(data: Groupe): Observable<Groupe> {
    return this.http.post<Groupe>(this.api, data);
  }

  // Mettre à jour un groupe
  update(id: number, data: Groupe): Observable<Groupe> {
    return this.http.put<Groupe>(`${this.api}/${id}`, data);
  }

  // Supprimer un groupe
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.api}/${id}`);
  }
}