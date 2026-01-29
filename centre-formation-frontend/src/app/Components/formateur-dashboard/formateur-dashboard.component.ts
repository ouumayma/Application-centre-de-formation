import { Component, OnInit, ViewChild } from '@angular/core';
import { AuthService } from 'src/app/Services/auth.service';
import { CoursService } from 'src/app/Services/cours.service';
import { FormateurService } from 'src/app/Services/formateur.service';
import { Cours } from 'src/Models/Cours';
import { Formateur } from 'src/Models/Formateur';
import { QuizGeneratorComponent } from '../quiz-generator/quiz-generator.component';

@Component({
  selector: 'app-formateur-dashboard',
  templateUrl: './formateur-dashboard.component.html',
  styleUrls: ['./formateur-dashboard.component.css']
})
export class FormateurDashboardComponent implements OnInit {
  formateur: Formateur | null = null;
  mesCours: Cours[] = [];
  loading: boolean = false;
  formateurId: number | null = null;

  stats = {
    totalCours: 0,
    totalInscrits: 0,
    totalHeures: 0
  };

  constructor(
    private authService: AuthService,
    private coursService: CoursService,
    private formateurService: FormateurService
  ) { }

  @ViewChild(QuizGeneratorComponent) quizGenerator!: QuizGeneratorComponent;

  openQuizDialog() {
    this.quizGenerator.showDialog();
  }

  ngOnInit(): void {
    const user = this.authService.getCurrentUser();
    if (user) {
      this.loadFormateurData(user.id);
    }
  }

  loadFormateurData(userId: number): void {
    this.loading = true;

    // 1. Récupérer le formateur associé au User connecté
    this.formateurService.getByUserId(userId).subscribe({
      next: (data) => {
        this.formateur = data;
        if (this.formateur && this.formateur.id) {
          this.formateurId = this.formateur.id;
          // 2. Charger les cours avec le VRAI ID du formateur
          this.loadCours(this.formateur.id);
        }
      },
      error: (err) => {
        console.error('Erreur chargement formateur', err);
        this.loading = false;
      }
    });
  }

  loadCours(formateurId: number): void {
    this.coursService.getByFormateur(formateurId).subscribe({
      next: (cours) => {
        this.mesCours = cours;
        this.calculerStats();
        this.loading = false;
      },
      error: (err) => {
        console.error('Erreur chargement cours', err);
        this.loading = false;
      }
    });
  }

  calculerStats(): void {
    this.stats.totalCours = this.mesCours.length;
    this.stats.totalInscrits = this.mesCours.reduce((sum, cours) =>
      sum + (cours.nbInscrits || 0), 0
    );
    this.stats.totalHeures = this.mesCours.reduce((sum, cours) =>
      sum + (cours.nbHeures || 0), 0
    );
  }
}