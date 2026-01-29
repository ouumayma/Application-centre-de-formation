import { Component, OnInit, HostListener, Inject, PLATFORM_ID } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';

interface GestionCard {
  id: number;
  titre: string;
  description: string;
  icon: string;
  imageUrl: string;
}

interface Photo {
  id: number;
  url: string;
  alt: string;
}

@Component({
  selector: 'app-vitrine',
  templateUrl: './vitrine.component.html',
  styleUrls: ['./vitrine.component.css']
})
export class VitrineComponent implements OnInit {
  
  currentYear: number = new Date().getFullYear();
  
  // États pour les animations
  isHeroVisible = false;
  isGestionVisible = false;
  isCentreVisible = false;
  
  // Cartes de gestion
  gestionCards: GestionCard[] = [
    {
      id: 1,
      titre: 'Étudiants',
      description: 'Gestion des inscriptions et des notes',
      icon: 'fas fa-user-graduate',
      imageUrl: 'https://images.unsplash.com/photo-1523240795612-9a054b0db644?w=400&h=300&fit=crop'
    },
    {
      id: 2,
      titre: 'Formateurs',
      description: 'Gestion des enseignants et cours spécialisés',
      icon: 'fas fa-chalkboard-teacher',
      imageUrl: 'https://images.unsplash.com/photo-1552664730-d307ca884978?w=400&h=300&fit=crop'
    },
    {
      id: 3,
      titre: 'Cours',
      description: 'Planification et suivi des formations',
      icon: 'fas fa-book-open',
      imageUrl: 'https://images.unsplash.com/photo-1524178232363-1fb2b075b655?w=400&h=300&fit=crop'
    }
  ];
  
  // Photos du centre
  centrePhotos: Photo[] = [
    {
      id: 1,
      url: 'https://images.unsplash.com/photo-1522071820081-009f0129c71c?w=400&h=300&fit=crop',
      alt: 'Espace de travail collaboratif'
    },
    {
      id: 2,
      url: 'https://images.unsplash.com/photo-1531482615713-2afd69097998?w=400&h=300&fit=crop',
      alt: 'Salle de formation moderne'
    },
    {
      id: 3,
      url: 'https://images.unsplash.com/photo-1556761175-b413da4baf72?w=400&h=300&fit=crop',
      alt: 'Étudiants en apprentissage'
    }
  ];
  
  constructor(@Inject(PLATFORM_ID) private platformId: Object) {}
  
  ngOnInit(): void {
    // Animation initiale
    setTimeout(() => {
      this.isHeroVisible = true;
    }, 200);
    
    // Initialiser l'observation du scroll
    if (isPlatformBrowser(this.platformId)) {
      this.initScrollAnimations();
    }
  }
  
  @HostListener('window:scroll', [])
  onWindowScroll(): void {
    this.checkElementsInView();
  }
  
  private initScrollAnimations(): void {
    if ('IntersectionObserver' in window) {
      const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
          if (entry.isIntersecting) {
            entry.target.classList.add('visible');
          }
        });
      }, {
        threshold: 0.15,
        rootMargin: '0px 0px -80px 0px'
      });
      
      document.querySelectorAll('.animate-on-scroll').forEach(el => {
        observer.observe(el);
      });
    }
  }
  
  private checkElementsInView(): void {
    if (isPlatformBrowser(this.platformId)) {
      const scrollPosition = window.scrollY + window.innerHeight;
      const gestionSection = document.querySelector('.gestion');
      const centreSection = document.querySelector('.centre');
      
      if (gestionSection && !this.isGestionVisible) {
        const gestionTop = gestionSection.getBoundingClientRect().top + window.scrollY;
        if (scrollPosition > gestionTop + 100) {
          this.isGestionVisible = true;
        }
      }
      
      if (centreSection && !this.isCentreVisible) {
        const centreTop = centreSection.getBoundingClientRect().top + window.scrollY;
        if (scrollPosition > centreTop + 100) {
          this.isCentreVisible = true;
        }
      }
    }
  }
  
  scrollToGestion(): void {
    if (isPlatformBrowser(this.platformId)) {
      const element = document.getElementById('gestion');
      if (element) {
        element.scrollIntoView({ behavior: 'smooth', block: 'start' });
      }
    }
  }
  
  onCardClick(cardId: number): void {
    console.log(`Carte cliquée: ${cardId}`);
    // Navigation ou action selon la carte
  }
}