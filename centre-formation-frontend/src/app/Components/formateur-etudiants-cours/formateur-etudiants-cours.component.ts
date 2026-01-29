import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { CoursService } from 'src/app/Services/cours.service';
import { EtudiantInscription } from 'src/Models/EtudiantInscription';

@Component({
  selector: 'app-formateur-etudiants-cours',
  templateUrl: './formateur-etudiants-cours.component.html',
  styleUrls: ['./formateur-etudiants-cours.component.css']
})
export class FormateurEtudiantsCoursComponent implements OnInit {
  coursId: number | null = null;
  cours: any = null;
  etudiants: EtudiantInscription[] = [];
  loading: boolean = false;
  error: string = '';
  
  // Tri
  sortField: keyof EtudiantInscription = 'nom';
  sortDirection: 'asc' | 'desc' = 'asc';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private coursService: CoursService
  ) {}

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      this.coursId = +params['id'];
      if (this.coursId) {
        this.loadCours();
        this.loadEtudiants();
      }
    });
  }

  loadCours(): void {
    if (!this.coursId) return;
    
    this.coursService.getById(this.coursId).subscribe({
      next: (data) => {
        this.cours = data;
      },
      error: (err) => {
        console.error('Erreur chargement cours:', err);
      }
    });
  }

  loadEtudiants(): void {
    if (!this.coursId) return;

    this.loading = true;
    this.error = '';

    this.coursService.getEtudiantsInscrits(this.coursId).subscribe({
      next: (data: EtudiantInscription[]) => {
        this.etudiants = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Erreur lors du chargement des étudiants';
        this.loading = false;
        console.error(err);
      }
    });
  }

  sortBy(field: keyof EtudiantInscription): void {
    if (this.sortField === field) {
      this.sortDirection = this.sortDirection === 'asc' ? 'desc' : 'asc';
    } else {
      this.sortField = field;
      this.sortDirection = 'asc';
    }

    this.etudiants.sort((a, b) => {
      const valueA = a[field];
      const valueB = b[field];
      
      if (valueA == null) return 1;
      if (valueB == null) return -1;
      
      if (typeof valueA === 'string' && typeof valueB === 'string') {
        return this.sortDirection === 'asc' 
          ? valueA.localeCompare(valueB)
          : valueB.localeCompare(valueA);
      }
      
      if (typeof valueA === 'number' && typeof valueB === 'number') {
        return this.sortDirection === 'asc' 
          ? valueA - valueB
          : valueB - valueA;
      }
      
      return 0;
    });
  }

  getSortIcon(field: string): string {
    if (this.sortField !== field) return 'bi-sort-down';
    return this.sortDirection === 'asc' ? 'bi-sort-down' : 'bi-sort-up';
  }

  getMoyenneColor(moyenne: number = 0): string {
    if (moyenne >= 16) return 'text-success';
    if (moyenne >= 12) return 'text-primary';
    if (moyenne >= 10) return 'text-warning';
    return 'text-danger';
  }

  gererNotes(etudiantId: number): void {
    this.router.navigate(['/formateur/cours', this.coursId, 'notes'], {
      queryParams: { etudiantId }
    });
  }

  // NOUVELLE MÉTHODE : Pour naviguer vers la gestion des notes
  navigateToNotes(): void {
    this.router.navigate(['/formateur/cours', this.coursId, 'notes']);
  }

  getNbNotesTotal(): number {
    return this.etudiants.reduce((acc, etudiant) => acc + (etudiant.nbNotes || 0), 0);
  }

  getMoyenneCours(): number {
    if (this.etudiants.length === 0) return 0;
    
    const etudiantsAvecNotes = this.etudiants.filter(e => e.nbNotes && e.nbNotes > 0);
    if (etudiantsAvecNotes.length === 0) return 0;
    
    const sum = etudiantsAvecNotes.reduce((acc, etudiant) => acc + (etudiant.moyenne || 0), 0);
    return Math.round((sum / etudiantsAvecNotes.length) * 100) / 100;
  }

  retour(): void {
    this.router.navigate(['/formateur/mes-cours']);
  }

  exportListe(): void {
    alert('Fonctionnalité d\'export à implémenter');
  }
}