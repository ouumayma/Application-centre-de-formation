import { Component, OnInit } from '@angular/core';
import { AuthService } from 'src/app/Services/auth.service';
import { NoteService } from 'src/app/Services/note.service';
import { EtudiantService } from 'src/app/Services/etudiant.service';
import { MessageService } from 'primeng/api';
import { Note } from 'src/Models/Note';
import { Etudiant } from 'src/Models/Etudiant';

@Component({
  selector: 'app-etudiant-notes',
  templateUrl: './etudiant-notes.component.html',
  styleUrls: ['./etudiant-notes.component.css']
})
export class EtudiantNotesComponent implements OnInit {

  etudiantId: number | null = null;
  etudiantNomComplet: string = '';
  notes: Note[] = [];
  moyenneGenerale: number | null = null;
  loading = true;

  constructor(
    private noteService: NoteService,
    private etudiantService: EtudiantService,
    private authService: AuthService,
    private messageService: MessageService
  ) {}

  ngOnInit(): void {
    const user = this.authService.getCurrentUser();
    console.log('Utilisateur connecté :', user);

    if (user && user.id && user.role === 'ETUDIANT') {
      // Récupérer l'étudiant lié au User
      this.etudiantService.getByUserId(user.id).subscribe({
        next: (etudiant: Etudiant) => {
          // Forcer à number ou null si undefined
          this.etudiantId = etudiant.id ?? null;
          this.etudiantNomComplet = `${etudiant.prenom || ''} ${etudiant.nom || ''}`.trim();

          // Appeler chargerNotesEtMoyenne uniquement si etudiantId est défini
          if (this.etudiantId !== null) {
            this.chargerNotesEtMoyenne(this.etudiantId);
          } else {
            this.messageService.add({
              severity: 'warn',
              summary: 'Erreur',
              detail: 'Identifiant de l\'étudiant non défini'
            });
            this.loading = false;
          }
        },
        error: (err) => {
          this.messageService.add({
            severity: 'error',
            summary: 'Erreur',
            detail: 'Impossible de récupérer l\'étudiant associé'
          });
          console.error(err);
          this.loading = false;
        }
      });
    } else {
      this.messageService.add({
        severity: 'warn',
        summary: 'Accès refusé',
        detail: 'Vous devez être connecté en tant qu\'étudiant'
      });
      this.loading = false;
    }
  }

  /**
   * Charge les notes et la moyenne de l'étudiant
   */
  chargerNotesEtMoyenne(etudiantId: number): void {
    this.loading = true;

    // Charger les notes
    this.noteService.getByEtudiant(etudiantId).subscribe({
      next: (data) => {
        this.notes = data || [];
        console.log('📝 Notes chargées :', this.notes);
        this.loading = false;
      },
      error: (err) => {
        this.messageService.add({
          severity: 'error',
          summary: 'Erreur',
          detail: 'Impossible de charger les notes'
        });
        console.error('❌ Erreur chargement notes:', err);
        this.loading = false;
      }
    });

    // Charger la moyenne
    this.noteService.getMoyenneEtudiant(etudiantId).subscribe({
      next: (moyenne) => {
        this.moyenneGenerale = moyenne;
        console.log('📊 Moyenne générale :', this.moyenneGenerale);
      },
      error: (err) => {
        console.warn('⚠️ Moyenne non disponible:', err);
        this.moyenneGenerale = null;
      }
    });
  }

  /**
   * Retourne la classe CSS pour une note selon sa valeur
   */
  getNoteClass(valeur: number): string {
    if (valeur >= 16) {
      return 'bg-success';  // Excellent (16-20)
    } else if (valeur >= 14) {
      return 'bg-info';     // Très bien (14-15.9)
    } else if (valeur >= 12) {
      return 'bg-warning';  // Bien (12-13.9)
    } else if (valeur >= 10) {
      return 'bg-secondary'; // Passable (10-11.9)
    } else {
      return 'bg-danger';   // Insuffisant (0-9.9)
    }
  }

  /**
   * Retourne la sévérité pour le tag PrimeNG selon le type d'évaluation
   */
  getTypeSeverity(type: string): string {
    const t = type?.toUpperCase() || '';
    
    switch (t) {
      case 'EXAMEN':
        return 'danger';      // Rouge pour examen
      case 'CONTROLE_CONTINU':
      case 'CONTRÔLE_CONTINU':
      case 'CONTROLE':
        return 'info';        // Bleu pour contrôle continu
      case 'PROJET':
        return 'success';     // Vert pour projet
      case 'TP':
      case 'TRAVAUX_PRATIQUES':
        return 'warning';     // Orange pour TP
      default:
        return 'secondary';   // Gris pour autre
    }
  }

  /**
   * Formate le type d'évaluation pour l'affichage
   */
  formatTypeEvaluation(type: string): string {
    if (!type) return '—';
    
    const formattage: { [key: string]: string } = {
      'EXAMEN': 'Examen',
      'CONTROLE_CONTINU': 'Contrôle Continu',
      'CONTRÔLE_CONTINU': 'Contrôle Continu',
      'CONTROLE': 'Contrôle',
      'PROJET': 'Projet',
      'TP': 'TP',
      'TRAVAUX_PRATIQUES': 'Travaux Pratiques'
    };

    const typeUpper = type.toUpperCase();
    return formattage[typeUpper] || type;
  }

  /**
   * Retourne la classe d'icône pour la moyenne (stats card)
   */
  getMoyenneIconClass(): string {
    if (this.moyenneGenerale === null) return 'bg-secondary';
    
    if (this.moyenneGenerale >= 16) {
      return 'bg-success';
    } else if (this.moyenneGenerale >= 14) {
      return 'bg-info';
    } else if (this.moyenneGenerale >= 12) {
      return 'bg-warning';
    } else if (this.moyenneGenerale >= 10) {
      return 'bg-secondary';
    } else {
      return 'bg-danger';
    }
  }

  /**
   * Retourne la dernière note obtenue (formatée)
   */
  getDerniereNote(): string {
    if (!this.notes || this.notes.length === 0) {
      return '—';
    }

    // Trier les notes par date (plus récente en premier)
    const notesTries = [...this.notes].sort((a, b) => {
      const dateA = a.dateEvaluation ? new Date(a.dateEvaluation).getTime() : 0;
      const dateB = b.dateEvaluation ? new Date(b.dateEvaluation).getTime() : 0;
      return dateB - dateA;
    });

    const derniere = notesTries[0];
    return derniere?.valeur !== undefined ? `${derniere.valeur}/20` : '—';
  }
}