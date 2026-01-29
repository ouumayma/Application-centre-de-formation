import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Formateur } from 'src/Models/Formateur';

@Injectable({
  providedIn: 'root'
})
export class FormateurService {

private api = "http://localhost:8080/api/formateurs";

  constructor(private http: HttpClient) {}

  // Récupérer tous les formateurs
  getAll(): Observable<Formateur[]> {
    return this.http.get<Formateur[]>(this.api);
  }

  // Récupérer un formateur par ID
  getById(id: number): Observable<Formateur> {
    return this.http.get<Formateur>(`${this.api}/${id}`);
  }

  // Récupérer un formateur par User ID
  getByUserId(userId: number): Observable<Formateur> {
    return this.http.get<Formateur>(`${this.api}/user/${userId}`);
  }

  // Créer un nouveau formateur
  create(data: Formateur): Observable<Formateur> {
    return this.http.post<Formateur>(this.api, data);
  }

  // Mettre à jour un formateur
  update(id: number, data: Formateur): Observable<Formateur> {
    return this.http.put<Formateur>(`${this.api}/${id}`, data);
  }

  // Supprimer un formateur
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.api}/${id}`);
  }

  // Rechercher des formateurs (si votre API le supporte)
  search(query: string): Observable<Formateur[]> {
    return this.http.get<Formateur[]>(`${this.api}/search?q=${query}`);
  }

  // Récupérer les formateurs par spécialité (si votre API le supporte)
  getBySpecialite(specialite: string): Observable<Formateur[]> {
    return this.http.get<Formateur[]>(`${this.api}/specialite/${specialite}`);
  }
}


