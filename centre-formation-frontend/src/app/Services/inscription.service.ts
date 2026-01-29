import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { EtudiantInscription } from 'src/Models/EtudiantInscription';
import { Inscription } from 'src/Models/Inscription';

@Injectable({
  providedIn: 'root'
})
export class InscriptionService {
  private api = "http://localhost:8080/api/inscriptions";

  constructor(private http: HttpClient) {}

  // Récupérer toutes les inscriptions
  getAll(): Observable<Inscription[]> {
    return this.http.get<Inscription[]>(this.api);
  }

  // Récupérer une inscription par ID
  getById(id: number): Observable<Inscription> {
    return this.http.get<Inscription>(`${this.api}/${id}`);
  }

  // Récupérer les inscriptions par cours
  getByCours(coursId: number): Observable<Inscription[]> {
    return this.http.get<Inscription[]>(`${this.api}/cours/${coursId}`);
  }

  // Récupérer les inscriptions par étudiant
  getByEtudiant(etudiantId: number): Observable<Inscription[]> {
    return this.http.get<Inscription[]>(`${this.api}/etudiant/${etudiantId}`);
  }
  // Récupérer les étudiants inscrits à un cours
  getEtudiantsByCours(coursId: number): Observable<EtudiantInscription[]> {
    return this.http.get<EtudiantInscription[]>(`${this.api}/cours/${coursId}/etudiants`);
  }

  // Créer une inscription
  create(data: any): Observable<Inscription> {
    return this.http.post<Inscription>(this.api, data);
  }

  // Annuler une inscription (changer le statut)
  annuler(id: number): Observable<void> {
    return this.http.put<void>(`${this.api}/${id}/annuler`, {});
  }

  // Supprimer définitivement une inscription
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.api}/${id}`);
  }

  // Mettre à jour une inscription
  update(id: number, data: any): Observable<Inscription> {
    return this.http.put<Inscription>(`${this.api}/${id}`, data);
  }
}