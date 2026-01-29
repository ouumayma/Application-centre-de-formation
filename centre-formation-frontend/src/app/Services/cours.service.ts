import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Cours } from 'src/Models/Cours';
import { EtudiantInscription } from 'src/Models/EtudiantInscription';

@Injectable({
  providedIn: 'root'
})
export class CoursService {
  private api = "http://localhost:8080/api/cours";

  constructor(private http: HttpClient) {}


  // Récupérer les étudiants inscrits à un cours spécifique
  getEtudiantsInscrits(coursId: number): Observable<EtudiantInscription[]> {
    return this.http.get<EtudiantInscription[]>(`${this.api}/${coursId}/etudiants`);
  }
  getAll(): Observable<Cours[]> {
    return this.http.get<Cours[]>(this.api);
  }

  getById(id: number): Observable<Cours> {
    return this.http.get<Cours>(`${this.api}/${id}`);
  }

  // Add this method
  getByFormateur(formateurId: number): Observable<Cours[]> {
  return this.http.get<Cours[]>(`${this.api}/formateur/${formateurId}`);
}


  create(data: any): Observable<Cours> {
    return this.http.post<Cours>(this.api, data);
  }

  update(id: number, data: any): Observable<Cours> {
    return this.http.put<Cours>(`${this.api}/${id}`, data);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.api}/${id}`);
  }
}