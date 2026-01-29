import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { LoginRequest } from 'src/Models/LoginRequest';
import { AuthService } from '../Services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  credentials: LoginRequest = {
    username: '',
    password: ''
  };
  
  error: string = '';
  loading: boolean = false;

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

onSubmit(): void {
  this.loading = true;
  this.error = '';

  this.authService.login(this.credentials).subscribe({
    next: (user) => {
      this.loading = false;
      this.redirectToDashboard(user);
    },
    error: (err) => {
      this.loading = false;
      if (err.status === 401) {
        this.error = 'Nom d\'utilisateur ou mot de passe incorrect';
      } else {
        this.error = 'Erreur serveur';
      }
    }
  });
}

private redirectToDashboard(user: any): void {
  if (!user) {
    this.error = 'Utilisateur non trouvé';
    return;
  }

  switch (user.role) {
    case 'ADMIN':
      this.router.navigate(['/admin/dashboard']);
      break;
    case 'FORMATEUR':
      this.router.navigate(['/formateur/dashboard']);
      break;
    case 'ETUDIANT':
      this.router.navigate(['/etudiant/dashboard']);
      break;
    default:
      this.router.navigate(['/']);
  }
}

}