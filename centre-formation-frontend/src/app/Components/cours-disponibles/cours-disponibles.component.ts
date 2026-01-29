import { Component, OnInit } from '@angular/core';
import { AuthService } from 'src/app/Services/auth.service';
import { CoursService } from 'src/app/Services/cours.service';
import { InscriptionService } from 'src/app/Services/inscription.service';
import { EtudiantService } from 'src/app/Services/etudiant.service';
import { Cours } from 'src/Models/Cours';
import { Inscription } from 'src/Models/Inscription';

@Component({
  selector: 'app-cours-disponibles',
  templateUrl: './cours-disponibles.component.html',
  styleUrls: ['./cours-disponibles.component.css']
})
export class CoursDisponiblesComponent implements OnInit {

  cours: Cours[] = [];
  loading = false;
  error = '';
  etudiantUserId: number | null = null;

  // Propriétés pour les notes (section Mes Notes)
  notes: any[] = [];
  moyenneGenerale: number | null = null;
  etudiantNomComplet: string = '';

  constructor(
    private authService: AuthService,
    private etudiantService: EtudiantService
  ) {}

  ngOnInit(): void {
    const user = this.authService.getCurrentUser();

    if (!user || user.role !== 'ETUDIANT') {
      this.error = 'Accès refusé';
      return;
    }

    this.etudiantUserId = user.id;
    this.loadMesCours();
    this.loadMesNotes();
  }

  /**
   * Charge les cours de l'étudiant
   */
  loadMesCours(): void {
    if (!this.etudiantUserId) return;

    this.loading = true;

    this.etudiantService.getCoursByUserId(this.etudiantUserId).subscribe({
      next: (data) => {
        console.log('📘 Cours de létudiant :', data);
        this.cours = data;
        this.loading = false;
      },
      error: (err) => {
        console.error('❌ Erreur chargement cours étudiant', err);
        this.error = 'Impossible de charger vos cours';
        this.loading = false;
      }
    });
  }

  /**
   * Charge les notes de l'étudiant
   * TODO: Remplacer par votre service de notes réel
   */
  loadMesNotes(): void {
    if (!this.etudiantUserId) return;

    // TODO: Appeler votre service de notes
    // Exemple:
    // this.notesService.getNotesByUserId(this.etudiantUserId).subscribe({
    //   next: (data) => {
    //     this.notes = data.notes;
    //     this.moyenneGenerale = data.moyenne;
    //     this.etudiantNomComplet = data.nomComplet;
    //   },
    //   error: (err) => {
    //     console.error('❌ Erreur chargement notes', err);
    //   }
    // });

    // Pour l'instant, données de test (à supprimer quand vous aurez le vrai service)
    setTimeout(() => {
      this.notes = [
        {
          coursTitre: 'Mathématiques',
          valeur: 15.5,
          typeEvaluation: 'Examen',
          dateEvaluation: new Date('2024-01-15'),
          commentaire: 'Bon travail'
        },
        {
          coursTitre: 'Programmation',
          valeur: 17.0,
          typeEvaluation: 'Projet',
          dateEvaluation: new Date('2024-01-20'),
          commentaire: 'Excellent'
        }
      ];
      this.moyenneGenerale = 16.25;
      this.etudiantNomComplet = 'John Doe'; // Remplacer par le vrai nom
    }, 500);
  }

  /**
   * Calcule le total des heures de cours
   */
  getTotalHeures(): number {
    return this.cours.reduce((total, cours) => {
      return total + (cours.nbHeures || 0);
    }, 0);
  }

  /**
   * Retourne la classe CSS pour une note selon sa valeur
   * @param valeur - La note sur 20
   */
  getNoteClass(valeur: number): string {
    if (valeur >= 16) {
      return 'bg-success';  // Vert pour les excellentes notes
    } else if (valeur >= 12) {
      return 'bg-warning';  // Orange pour les bonnes notes
    } else if (valeur >= 10) {
      return 'bg-secondary'; // Gris pour les notes moyennes
    } else {
      return 'bg-danger';   // Rouge pour les notes faibles
    }
  }

  /**
   * Retourne la sévérité pour le tag PrimeNG selon le type d'évaluation
   * @param type - Le type d'évaluation
   */
  getTypeSeverity(type: string): string {
    const typeLower = type?.toLowerCase() || '';
    
    if (typeLower.includes('examen') || typeLower.includes('exam')) {
      return 'danger';
    } else if (typeLower.includes('projet') || typeLower.includes('project')) {
      return 'success';
    } else if (typeLower.includes('tp') || typeLower.includes('pratique')) {
      return 'info';
    } else if (typeLower.includes('contrôle') || typeLower.includes('test')) {
      return 'warning';
    } else {
      return 'secondary';
    }
  }
}