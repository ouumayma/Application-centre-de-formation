import { Component, OnInit } from '@angular/core';
import { AuthService } from 'src/app/Services/auth.service';
import { EtudiantService } from 'src/app/Services/etudiant.service';
import { NoteService } from 'src/app/Services/note.service';
import { MessageService } from 'primeng/api';
import { Cours } from 'src/Models/Cours';
import { Note } from 'src/Models/Note';
import { Etudiant } from 'src/Models/Etudiant';

@Component({
  selector: 'app-etudiant-dashboard',
  templateUrl: './etudiant-dashboard.component.html',
  styleUrls: ['./etudiant-dashboard.component.css']
})
export class EtudiantDashboardComponent implements OnInit {

  etudiantId: number | null = null;
  userId: number | null = null;
  etudiantNomComplet: string = '';
  cours: Cours[] = [];
  notes: Note[] = [];
  moyenneGenerale: number | null = null;
  loading: boolean = true;

  constructor(
    private authService: AuthService,
    private etudiantService: EtudiantService,
    private noteService: NoteService,
    private messageService: MessageService
  ) {}

  ngOnInit(): void {
    const user = this.authService.getCurrentUser();
    console.log('👤 Utilisateur connecté :', user);

    if (!user || user.role !== 'ETUDIANT') {
      this.messageService.add({
        severity: 'warn',
        summary: 'Accès refusé',
        detail: 'Vous devez être connecté en tant qu\'étudiant'
      });
      this.loading = false;
      return;
    }

    this.userId = user.id;

    // Récupérer l'étudiant lié au User
    this.etudiantService.getByUserId(user.id).subscribe({
      next: (etudiant: Etudiant) => {
        this.etudiantId = etudiant.id ?? null;
        this.etudiantNomComplet = `${etudiant.prenom || ''} ${etudiant.nom || ''}`.trim();

        console.log('📋 Étudiant récupéré - ID:', this.etudiantId, 'Nom:', this.etudiantNomComplet);

        if (this.etudiantId !== null && this.userId !== null) {
          this.chargerCoursNotesEtMoyenne(this.etudiantId, this.userId);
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
        console.error('❌ Erreur récupération étudiant:', err);
        this.loading = false;
      }
    });
  }

  /**
   * Charge les cours, notes et moyenne de l'étudiant
   */
  chargerCoursNotesEtMoyenne(etudiantId: number, userId: number): void {
    this.loading = true;
    let loadingCount = 0;
    const totalRequests = 3;

    const checkLoadingComplete = () => {
      loadingCount++;
      if (loadingCount >= totalRequests) {
        this.loading = false;
        console.log('✅ Chargement terminé');
      }
    };

    // 🔹 Charger les cours inscrits (utilise userId du User connecté)
    this.etudiantService.getCoursByUserId(userId).subscribe({
      next: (data: Cours[]) => {
        this.cours = data || [];
        console.log('📘 Cours chargés:', this.cours.length, 'cours');
        checkLoadingComplete();
      },
      error: (err) => {
        console.error('❌ Erreur chargement cours:', err);
        this.messageService.add({
          severity: 'error',
          summary: 'Erreur',
          detail: 'Impossible de charger les cours'
        });
        this.cours = [];
        checkLoadingComplete();
      }
    });

    // 🔹 Charger les notes (utilise etudiantId de l'Etudiant)
    this.noteService.getByEtudiant(etudiantId).subscribe({
      next: (data: Note[]) => {
        this.notes = data || [];
        console.log('📝 Notes chargées:', this.notes.length, 'notes');
        checkLoadingComplete();
      },
      error: (err) => {
        console.error('❌ Erreur chargement notes:', err);
        this.messageService.add({
          severity: 'error',
          summary: 'Erreur',
          detail: 'Impossible de charger les notes'
        });
        this.notes = [];
        checkLoadingComplete();
      }
    });

    // 🔹 Charger la moyenne générale
    this.noteService.getMoyenneEtudiant(etudiantId).subscribe({
      next: (res: any) => {
        // Gérer différents formats de réponse
        if (typeof res === 'number') {
          this.moyenneGenerale = res;
        } else if (res && typeof res.moyenne === 'number') {
          this.moyenneGenerale = res.moyenne;
        } else {
          this.moyenneGenerale = null;
        }
        console.log('📊 Moyenne générale:', this.moyenneGenerale);
        checkLoadingComplete();
      },
      error: (err) => {
        console.warn('⚠️ Moyenne non disponible:', err);
        this.moyenneGenerale = null;
        checkLoadingComplete();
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
}