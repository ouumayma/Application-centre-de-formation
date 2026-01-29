import { Component, OnInit } from '@angular/core';
import { EtudiantService } from 'src/app/Services/etudiant.service';
import { Etudiant } from 'src/Models/Etudiant';
import { Router } from '@angular/router';

@Component({
  selector: 'app-etudiant',
  templateUrl: './etudiant.component.html',
  styleUrls: ['./etudiant.component.css']
})
export class EtudiantListComponent implements OnInit {
  etudiants: Etudiant[] = [];
  loading: boolean = false;
  error: string = '';
  searchKeyword: string = '';

  constructor(
    private etudiantService: EtudiantService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadEtudiants();
  }

  loadEtudiants(): void {
    this.loading = true;
    this.etudiantService.getAll().subscribe({
      next: (data: Etudiant[]) => { // AJOUT DU TYPAGE
        this.etudiants = data;
        this.loading = false;
      },
      error: (err: any) => { // AJOUT DU TYPAGE
        this.error = 'Erreur lors du chargement des étudiants';
        this.loading = false;
        console.error(err);
      }
    });
  }

  search(): void {
    if (this.searchKeyword.trim()) {
      this.loading = true;
      this.etudiantService.search(this.searchKeyword).subscribe({
        next: (data: Etudiant[]) => { // AJOUT DU TYPAGE
          this.etudiants = data;
          this.loading = false;
        },
        error: (err: any) => { // AJOUT DU TYPAGE
          this.error = 'Erreur lors de la recherche';
          this.loading = false;
          console.error(err);
        }
      });
    } else {
      this.loadEtudiants();
    }
  }

  deleteEtudiant(id: number | undefined): void {
    if (!id) return;
    
    if (confirm('Êtes-vous sûr de vouloir supprimer cet étudiant ?')) {
      this.etudiantService.delete(id).subscribe({
        next: () => {
          this.loadEtudiants();
        },
        error: (err: any) => { // AJOUT DU TYPAGE
          this.error = 'Erreur lors de la suppression';
          console.error(err);
        }
      });
    }
  }

  editEtudiant(id: number | undefined): void {
    if (id) {
      this.router.navigate(['/admin/etudiants/edit', id]);
    }
  }

  addEtudiant(): void {
    this.router.navigate(['/admin/etudiants/new']);
  }
}