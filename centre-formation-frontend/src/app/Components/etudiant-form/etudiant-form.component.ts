import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { EtudiantService } from 'src/app/Services/etudiant.service';
import { Etudiant } from 'src/Models/Etudiant';

@Component({
  selector: 'app-etudiant-form',
  templateUrl: './etudiant-form.component.html',
  styleUrls: ['./etudiant-form.component.css']
})
export class EtudiantFormComponent implements OnInit {
  etudiant: Etudiant = {
    nom: '',
    prenom: '',
    email: ''
  };
  
  isEditMode: boolean = false;
  etudiantId: number | null = null;
  loading: boolean = false;
  error: string = '';

  constructor(
    private etudiantService: EtudiantService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      if (params['id']) {
        this.isEditMode = true;
        this.etudiantId = +params['id'];
        this.loadEtudiant();
      }
    });
  }

  loadEtudiant(): void {
    if (this.etudiantId) {
      this.loading = true;
      this.etudiantService.getById(this.etudiantId).subscribe({
        next: (data: Etudiant) => { // AJOUT DU TYPAGE
          this.etudiant = data;
          this.loading = false;
        },
        error: (err: any) => { // AJOUT DU TYPAGE
          this.error = 'Erreur lors du chargement de l\'étudiant';
          this.loading = false;
          console.error(err);
        }
      });
    }
  }

  onSubmit(): void {
    this.loading = true;
    this.error = '';

    if (this.isEditMode && this.etudiantId) {
      this.etudiantService.update(this.etudiantId, this.etudiant).subscribe({
        next: () => {
          this.router.navigate(['/admin/etudiants']);
        },
        error: (err: any) => { // AJOUT DU TYPAGE
          this.error = 'Erreur lors de la modification';
          this.loading = false;
          console.error(err);
        }
      });
    } else {
      this.etudiantService.create(this.etudiant).subscribe({
        next: () => {
          this.router.navigate(['/admin/etudiants']);
        },
        error: (err: any) => { // AJOUT DU TYPAGE
          this.error = 'Erreur lors de la création';
          this.loading = false;
          console.error(err);
        }
      });
    }
  }

  cancel(): void {
    this.router.navigate(['/admin/etudiants']);
  }
}