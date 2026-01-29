import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Etudiant } from 'src/Models/Etudiant';
import { Cours } from 'src/Models/Cours';

@Injectable({
  providedIn: 'root',
})
export class EtudiantService {
  private api = 'http://localhost:8080/api/etudiants';

  constructor(private http: HttpClient) {}

  getById(id: number): Observable<Etudiant> {
    return this.http.get<Etudiant>(`${this.api}/${id}`, {
      withCredentials: true,
    });
  }

  getByUserId(userId: number): Observable<Etudiant> {
    return this.http.get<Etudiant>(`${this.api}/user/${userId}`, {
      withCredentials: true,
    });
  }

  getCoursByUserId(userId: number): Observable<Cours[]> {
    console.log('📤 Appel getCoursByUserId avec userId =', userId);
    console.log('🌐 URL =', `${this.api}/user/${userId}/cours`);

    return this.http.get<Cours[]>(`${this.api}/user/${userId}/cours`, {
      withCredentials: true,
    });
  }

  getAll(): Observable<Etudiant[]> {
    return this.http.get<Etudiant[]>(this.api);
  }

  search(query: string): Observable<Etudiant[]> {
    return this.http.get<Etudiant[]>(`${this.api}/search?keyword=${query}`);
  }

  create(data: Etudiant): Observable<Etudiant> {
    return this.http.post<Etudiant>(this.api, data);
  }

  update(id: number, data: Etudiant): Observable<Etudiant> {
    return this.http.put<Etudiant>(`${this.api}/${id}`, data);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.api}/${id}`);
  }
}
