import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Note } from 'src/Models/Note';

@Injectable({
  providedIn: 'root'
})
export class NoteService {
  private api = "http://localhost:8080/api/notes";

  constructor(private http: HttpClient) { }

  // Récupérer toutes les notes
  getAll(): Observable<Note[]> {
    return this.http.get<Note[]>(this.api);
  }

  

  // Récupérer une note par ID
  getById(id: number): Observable<Note> {
    return this.http.get<Note>(`${this.api}/${id}`);
  }

  // Récupérer les notes par cours
  getByCours(coursId: number): Observable<Note[]> {
    return this.http.get<Note[]>(`${this.api}/cours/${coursId}`);
  }

  // Récupérer les notes par étudiant
  getByEtudiant(etudiantId: number): Observable<Note[]> {
    return this.http.get<Note[]>(`${this.api}/etudiant/${etudiantId}`);
  }

  // Créer une nouvelle note
  create(data: Note): Observable<Note> {
    return this.http.post<Note>(this.api, data);
  }

  // Mettre à jour une note
  update(id: number, data: Note): Observable<Note> {
    return this.http.put<Note>(`${this.api}/${id}`, data);
  }

  // Supprimer une note
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.api}/${id}`);
  }

 // Correct (ajoute /etudiant/)
getMoyenneEtudiant(etudiantId: number): Observable<number> {
  return this.http.get<number>(`${this.api}/moyenne/etudiant/${etudiantId}`);
}

  
 

  getByEtudiantAndCours(etudiantId: number, coursId: number): Observable<Note[]> {
    return this.http.get<Note[]>(`${this.api}/etudiant/${etudiantId}/cours/${coursId}`);
  }


  getMoyenneEtudiantByCours(etudiantId: number, coursId: number): Observable<number> {
    return this.http.get<number>(`${this.api}/moyenne/etudiant/${etudiantId}/cours/${coursId}`);
  }

  getMoyenneCours(coursId: number): Observable<number> {
    return this.http.get<number>(`${this.api}/moyenne/cours/${coursId}`);
  }
}