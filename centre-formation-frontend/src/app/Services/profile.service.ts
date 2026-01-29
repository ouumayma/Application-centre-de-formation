import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ProfileService {

  private apiFormateur = 'http://localhost:8080/api/formateurs/profil';
  private apiEtudiant  = 'http://localhost:8080/api/etudiants/profil';

  constructor(private http: HttpClient) {}


getMyStudentProfile(userId: number) {
  return this.http.get(`http://localhost:8080/api/etudiants/user/${userId}`, { withCredentials: true });
}

getMyFormateurProfile(userId: number) {
  return this.http.get(`http://localhost:8080/api/formateurs/${userId}`, { withCredentials: true });
}

updateEtudiantProfil(userId: number, data: any) {
  return this.http.put(`http://localhost:8080/api/etudiants/profil/${userId}`, data, { withCredentials: true });
}

updateFormateurProfil(userId: number, data: any) {
  return this.http.put(`http://localhost:8080/api/formateurs/profil/${userId}`, data, { withCredentials: true });
}


}
