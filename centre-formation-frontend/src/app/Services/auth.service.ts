import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { AuthResponse } from 'src/Models/AuthResponse';
import { BehaviorSubject, Observable } from 'rxjs';
import { RegisterRequest } from 'src/Models/RegisterRequest';
import { LoginRequest } from 'src/Models/LoginRequest';
import { tap } from 'rxjs/operators'; // ⭐ MANQUAIT

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private API_URL = 'http://localhost:8080/api/auth';

  private currentUserSubject = new BehaviorSubject<AuthResponse | null>(null);
  public currentUser$ = this.currentUserSubject.asObservable();

constructor(private http: HttpClient) {
  const savedUser = localStorage.getItem('user');
  if (savedUser) {
    this.currentUserSubject.next(JSON.parse(savedUser));
  }
}

  // ======================
  // AUTHENTIFICATION
  // ======================
login(credentials: LoginRequest): Observable<AuthResponse> {
  return this.http.post<AuthResponse>(`${this.API_URL}/login`, credentials, { withCredentials: true })
    .pipe(
      tap(user => {
        this.currentUserSubject.next(user);
        localStorage.setItem('user', JSON.stringify(user)); // ✅ AJOUT
      })
    );
}

  register(data: RegisterRequest): Observable<AuthResponse> {
    return this.http.post<AuthResponse>(
      `${this.API_URL}/register`, // ✅ BACKTICKS
      data,
      { withCredentials: true }
    ).pipe(
      tap(user => this.currentUserSubject.next(user))
    );
  }
getUser() {
  return JSON.parse(localStorage.getItem('user')!);
}

  logout(): void {
    this.currentUserSubject.next(null);
  }

  getCurrentUser(): AuthResponse | null {
    return this.currentUserSubject.value;
  }

  isAuthenticated(): boolean {
    return !!this.currentUserSubject.value;
  }

  hasRole(role: string): boolean {
    return this.currentUserSubject.value?.role === role;
  }

  hasAnyRole(roles: string[]): boolean {
    const user = this.getCurrentUser();
    return user ? roles.includes(user.role) : false;
  }
}
