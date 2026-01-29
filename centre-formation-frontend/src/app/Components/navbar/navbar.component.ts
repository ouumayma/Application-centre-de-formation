// navbar.component.ts
import { Component, OnInit, HostListener } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../Services/auth.service';
import { AuthResponse } from 'src/Models/AuthResponse';

@Component({
  selector: 'app-navbar',
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css']
})
export class NavbarComponent implements OnInit {
  currentUser: AuthResponse | null = null;
  showDropdown = false;
  showMobileMenu = false;
  isScrolled = false;

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    // S'abonner aux changements de l'utilisateur
    this.authService.currentUser$.subscribe(user => {
      this.currentUser = user;
    });
    
    // Vérifier l'utilisateur actuel au démarrage
    this.currentUser = this.authService.getCurrentUser();
  }

  @HostListener('window:scroll')
  onWindowScroll(): void {
    this.isScrolled = window.pageYOffset > 10;
  }

  toggleUserDropdown(): void {
    this.showDropdown = !this.showDropdown;
    if (this.showDropdown) {
      this.showMobileMenu = false;
    }
  }

  toggleMobileMenu(): void {
    this.showMobileMenu = !this.showMobileMenu;
    if (this.showMobileMenu) {
      this.showDropdown = false;
    }
  }

  closeAllMenus(): void {
    this.showDropdown = false;
    this.showMobileMenu = false;
  }

  getUserNom(): string {
    return this.currentUser?.nom || 'Utilisateur';
  }

  getUserPrenom(): string {
    return this.currentUser?.prenom || '';
  }

  getUserRole(): string {
    if (!this.currentUser?.role) return '';
    
    const roles = {
      'ADMIN': 'Administrateur',
      'FORMATEUR': 'Formateur',
      'ETUDIANT': 'Étudiant'
    };
    
    return roles[this.currentUser.role as keyof typeof roles] || this.currentUser.role;
  }

  isAdmin(): boolean {
    return this.currentUser?.role === 'ADMIN';
  }

  isFormateur(): boolean {
    return this.currentUser?.role === 'FORMATEUR';
  }

  isEtudiant(): boolean {
    return this.currentUser?.role === 'ETUDIANT';
  }

  logout(): void {
    this.closeAllMenus();
    this.authService.logout();
    this.router.navigate(['/login']);
  }

  // Fermer les menus en cliquant à l'extérieur
  @HostListener('document:click', ['$event'])
  onDocumentClick(event: MouseEvent): void {
    const target = event.target as HTMLElement;
    if (!target.closest('.user-dropdown') && !target.closest('.mobile-menu-btn')) {
      this.closeAllMenus();
    }
  }
}