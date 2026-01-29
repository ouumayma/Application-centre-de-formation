import { Component } from '@angular/core';
import { AuthService } from './Services/auth.service';

@Component({
  selector: 'app-root',
  template: `
    <!-- Afficher seulement si l'utilisateur est connecté ET n'est pas sur login/vitrine -->
    <div *ngIf="shouldShowLayout()">
      <!-- <app-sidebar></app-sidebar> -->
      <app-navbar></app-navbar>
    </div>
    
    <!-- Contenu principal -->
    <div [class.container]="shouldShowLayout()" [class.mt-4]="shouldShowLayout()">
      <router-outlet></router-outlet>
    </div>
  `
})
export class AppComponent {
  
  constructor(private authService: AuthService) {}
  
  shouldShowLayout(): boolean {
    // Récupérer l'URL actuelle
    const currentUrl = window.location.pathname;
    
    // Vérifier si l'utilisateur est authentifié
    const isAuthenticated = this.authService.isAuthenticated();
    
    // Routes où le layout ne doit PAS être affiché
    const excludedRoutes = ['/', '/login', '/register'];
    
    // Afficher le layout si:
    // 1. L'utilisateur est authentifié
    // 2. ET n'est pas sur une route exclue
    return isAuthenticated && !excludedRoutes.includes(currentUrl);
  }
}