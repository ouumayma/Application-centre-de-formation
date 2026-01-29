import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { AuthService } from 'src/app/Services/auth.service';
import { CoursService } from 'src/app/Services/cours.service';
import { Cours } from 'src/Models/Cours';

@Component({
  selector: 'app-formateur-cours-form',
  templateUrl: './formateur-cours-form.component.html',
  styleUrls: ['./formateur-cours-form.component.css']
})
export class FormateurCoursFormComponent implements OnInit {
  cours: Cours = {
    titre: '',
    description: '',
    nbHeures: 0,
    coefficient: 1.0,
    formateurId: undefined
  };

  isEditMode: boolean = false;
  coursId: number | null = null;
  loading: boolean = false;
  error: string = '';
  formateurId: number | null = null;

  constructor(
    private coursService: CoursService,
    private authService: AuthService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    const user = this.authService.getCurrentUser();
    if (user) {
      this.formateurId = user.id;
      this.cours.formateurId = user.id;
    }

    this.route.params.subscribe(params => {
      if (params['id']) {
        this.isEditMode = true;
        this.coursId = +params['id'];
        this.loadCours();
      }
    });
  }

  loadCours(): void {
    if (!this.coursId) return;

    this.loading = true;
    this.coursService.getById(this.coursId).subscribe({
      next: (cours) => {
        // Vérifier que c'est bien un cours du formateur connecté
        if (cours.formateurId !== this.formateurId) {
          this.error = 'Vous n\'êtes pas autorisé à modifier ce cours';
          this.router.navigate(['/formateur/mes-cours']);
          return;
        }
        
        this.cours = cours;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Erreur lors du chargement du cours';
        this.loading = false;
        console.error(err);
      }
    });
  }

  onSubmit(): void {
    this.loading = true;
    this.error = '';

    // Validation
    if (!this.cours.titre || this.cours.titre.trim() === '') {
      this.error = 'Le titre est obligatoire';
      this.loading = false;
      return;
    }

    if (!this.cours.nbHeures || this.cours.nbHeures <= 0) {
      this.error = 'Le nombre d\'heures doit être supérieur à 0';
      this.loading = false;
      return;
    }

    if (!this.cours.coefficient || this.cours.coefficient <= 0) {
      this.error = 'Le coefficient doit être supérieur à 0';
      this.loading = false;
      return;
    }

    // Préparer la requête
    const coursData = {
      titre: this.cours.titre,
      description: this.cours.description,
      nbHeures: this.cours.nbHeures,
      coefficient: this.cours.coefficient,
      formateurId: this.formateurId!
    };

    if (this.isEditMode && this.coursId) {
      // Modification
      this.coursService.update(this.coursId, coursData).subscribe({
        next: () => {
          this.router.navigate(['/formateur/mes-cours']);
        },
        error: (err) => {
          this.error = err.error?.message || 'Erreur lors de la modification';
          this.loading = false;
          console.error(err);
        }
      });
    } else {
      // Création
      this.coursService.create(coursData).subscribe({
        next: () => {
          this.router.navigate(['/formateur/mes-cours']);
        },
        error: (err) => {
          this.error = err.error?.message || 'Erreur lors de la création';
          this.loading = false;
          console.error(err);
        }
      });
    }
  }

  annuler(): void {
    this.router.navigate(['/formateur/mes-cours']);
  }
}