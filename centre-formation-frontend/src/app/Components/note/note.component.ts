// import { Component, OnInit } from '@angular/core';
// import { NoteService } from 'src/app/Services/note.service';
// import { Note } from 'src/Models/Note';
// import { ConfirmationService, MessageService } from 'primeng/api';

// @Component({
//   selector: 'app-notes-list',
//   templateUrl: './note.component.html',
//   styleUrls: ['./note.component.css'],
//   providers: [MessageService, ConfirmationService]
// })
// export class NotesListComponent implements OnInit {

//   // =============================
//   // DATA
//   // =============================
//   notesList: Note[] = [];
//   filteredNotes: Note[] = [];
//   notesByCours: { [cours: string]: Note[] } = {};

//   searchTerm: string = '';
//   loading: boolean = false;

//   moyenneGenerale: number = 0;

//   displayDetailDialog: boolean = false;
//   selectedNote: Note | null = null;

//   constructor(
//     private noteService: NoteService,
//     private messageService: MessageService,
//     private confirmationService: ConfirmationService
//   ) {}

//   ngOnInit(): void {
//     this.loadAllNotes();
//   }

//   // =============================
//   // LOAD NOTES
//   // =============================
//   loadAllNotes() {
//     this.loading = true;

//     this.noteService.getAll().subscribe({
//       next: (data) => {
//         this.notesList = data;
//         this.filteredNotes = data;

//         this.groupNotesByCours();
//         this.moyenneGenerale = this.calculateMoyenneGenerale();

//         this.loading = false;
//       },
//       error: (err) => {
//         console.error('Erreur lors du chargement des notes', err);
//         this.messageService.add({
//           severity: 'error',
//           summary: 'Erreur',
//           detail: 'Impossible de charger les notes'
//         });
//         this.loading = false;
//       }
//     });
//   }

//   // =============================
//   // SEARCH
//   // =============================
//   onSearch() {
//     if (!this.searchTerm.trim()) {
//       this.filteredNotes = this.notesList;
//     } else {
//       const term = this.searchTerm.toLowerCase();
//       this.filteredNotes = this.notesList.filter(note =>
//         note.etudiantNom?.toLowerCase().includes(term) ||
//         note.etudiantPrenom?.toLowerCase().includes(term) ||
//         note.coursTitre?.toLowerCase().includes(term) ||
//         note.typeEvaluation?.toLowerCase().includes(term)
//       );
//     }

//     this.groupNotesByCours();
//     this.moyenneGenerale = this.calculateMoyenneGenerale();
//   }

//   // =============================
//   // GROUP BY COURS
//   // =============================
//   groupNotesByCours() {
//     this.notesByCours = {};

//     this.filteredNotes.forEach(note => {
//       const cours = note.coursTitre || 'Autre';

//       if (!this.notesByCours[cours]) {
//         this.notesByCours[cours] = [];
//       }

//       this.notesByCours[cours].push(note);
//     });
//   }

//   // =============================
//   // STATISTICS
//   // =============================
//   calculateMoyenneGenerale(): number {
//     if (this.filteredNotes.length === 0) return 0;
//     const sum = this.filteredNotes.reduce((acc, n) => acc + n.valeur, 0);
//     return +(sum / this.filteredNotes.length).toFixed(2);
//   }

//   getMoyenneCours(notes: Note[]): number {
//     if (!notes || notes.length === 0) return 0;
//     const sum = notes.reduce((acc, n) => acc + n.valeur, 0);
//     return +(sum / notes.length).toFixed(2);
//   }

//   getTotalNotes(): number {
//     return this.filteredNotes.length;
//   }

//   getNombreCoursAvecNotes(): number {
//     return Object.keys(this.notesByCours).length;
//   }

//   getMeilleureNote(): number {
//     if (this.filteredNotes.length === 0) return 0;
//     return Math.max(...this.filteredNotes.map(n => n.valeur));
//   }

//   getCoursKeys(): string[] {
//     return Object.keys(this.notesByCours);
//   }

//   // =============================
//   // UI HELPERS
//   // =============================
//   getMoyenneClass(moyenne: number): string {
//     if (moyenne >= 16) return 'moyenne-excellente';
//     if (moyenne >= 14) return 'moyenne-bien';
//     if (moyenne >= 10) return 'moyenne-passable';
//     return 'moyenne-insuffisante';
//   }

//   getNoteClass(valeur: number): string {
//     if (valeur >= 16) return 'note-excellent';
//     if (valeur >= 14) return 'note-bien';
//     if (valeur >= 10) return 'note-moyen';
//     return 'note-insuffisant';
//   }

//   getTypeEvaluationLabel(type: string | undefined): string {
//     if (!type) return '';
//     const labels: { [key: string]: string } = {
//       'EXAMEN': 'Examen',
//       'CONTROLE': 'Contrôle',
//       'CONTROLE_CONTINU': 'Contrôle Continu',
//       'DEVOIR': 'Devoir',
//       'PROJET': 'Projet',
//       'TP': 'TP'
//     };
//     return labels[type] || type;
//   }

//   // =============================
//   // ACTIONS
//   // =============================
//   viewNote(note: Note) {
//     this.selectedNote = { ...note };
//     this.displayDetailDialog = true;
//   }

//   editNote(note: Note) {
//     this.messageService.add({
//       severity: 'info',
//       summary: 'Info',
//       detail: 'Fonctionnalité d’édition à venir'
//     });
//   }

//   deleteNote(note: Note) {
//     this.confirmationService.confirm({
//       message: `Voulez-vous vraiment supprimer cette note ?`,
//       header: 'Confirmation',
//       icon: 'pi pi-exclamation-triangle',
//       accept: () => {
//         if (note.id) {
//           this.noteService.delete(note.id).subscribe({
//             next: () => {
//               this.notesList = this.notesList.filter(n => n.id !== note.id);
//               this.onSearch();
//               this.messageService.add({
//                 severity: 'success',
//                 summary: 'Succès',
//                 detail: 'Note supprimée avec succès'
//               });
//             },
//             error: () => {
//               this.messageService.add({
//                 severity: 'error',
//                 summary: 'Erreur',
//                 detail: 'Impossible de supprimer la note'
//               });
//             }
//           });
//         }
//       }
//     });
//   }

//   showAddDialog() {
//     this.messageService.add({
//       severity: 'info',
//       summary: 'Info',
//       detail: 'Fonctionnalité d’ajout à venir'
//     });
//   }
// }

import { Component, OnInit } from '@angular/core';
import { NoteService } from 'src/app/Services/note.service';
import { CoursService } from 'src/app/Services/cours.service';
import { InscriptionService } from 'src/app/Services/inscription.service';
import { Note } from 'src/Models/Note';
import { Cours } from 'src/Models/Cours';
import { EtudiantInscription } from 'src/Models/EtudiantInscription';
import { ConfirmationService, MessageService } from 'primeng/api';
import { AuthService } from 'src/app/Services/auth.service';
import { FormateurService } from 'src/app/Services/formateur.service';

@Component({
  selector: 'app-notes-list',
  templateUrl: './note.component.html',
  styleUrls: ['./note.component.css'],
  providers: [MessageService, ConfirmationService]
})
export class NotesListComponent implements OnInit {

  // Données
  notesList: Note[] = [];
  filteredNotes: Note[] = [];
  notesByCours: { [cours: string]: Note[] } = {};

  searchTerm: string = '';
  loading: boolean = false;
  saving: boolean = false;

  moyenneGenerale: number = 0;

  // Dialogs
  displayDetailDialog: boolean = false;
  selectedNote: Note | null = null;

  displayEditDialog: boolean = false;
  isEditMode: boolean = false;
  currentNote: Partial<Note> = {};

  // Listes pour le formulaire
  coursList: Cours[] = [];
  etudiantsDisponibles: { id: number; nomComplet: string }[] = [];

  // Types d'évaluation
  typesEvaluation = [
    { label: 'Examen', value: 'EXAMEN' },
    { label: 'Contrôle', value: 'CONTROLE' },
    { label: 'Contrôle Continu', value: 'CONTROLE_CONTINU' },
    { label: 'Devoir', value: 'DEVOIR' },
    { label: 'Projet', value: 'PROJET' },
    { label: 'TP', value: 'TP' }
  ];

  constructor(
    private noteService: NoteService,
        private formateurService: FormateurService,

    private coursService: CoursService,
    private inscriptionService: InscriptionService,
    private authService: AuthService,
    private messageService: MessageService,
    private confirmationService: ConfirmationService
  ) { }

  ngOnInit(): void {
    this.loadAllNotes();
    this.loadCoursFormateur();
  }

  // ────────────────────────────────────────────────────────────────
  // CHARGEMENT DES DONNÉES
  // ────────────────────────────────────────────────────────────────

  loadAllNotes() {
    this.loading = true;
    this.noteService.getAll().subscribe({
      next: (data) => {
        this.notesList = data;
        this.filteredNotes = [...data];
        this.groupNotesByCours();
        this.moyenneGenerale = this.calculateMoyenneGenerale();
        this.loading = false;
      },
      error: () => {
        this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Impossible de charger les notes' });
        this.loading = false;
      }
    });
  }

  loadCoursFormateur() {
    const user = this.authService.getCurrentUser();
    if (user?.id) {
      this.formateurService.getByUserId(user.id).subscribe({
        next: (formateur) => {
          if (formateur && formateur.id) {
            this.coursService.getByFormateur(formateur.id).subscribe({
              next: (cours) => this.coursList = cours,
              error: () => this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Impossible de charger vos cours' })
            });
          } else {
            this.messageService.add({ severity: 'warn', summary: 'Info', detail: 'Profil formateur non trouvé' });
          }
        },
        error: () => this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Erreur lors de la récupération du profil formateur' })
      });
    }
  }

  // ────────────────────────────────────────────────────────────────
  // FORMULAIRE AJOUT / ÉDITION
  // ────────────────────────────────────────────────────────────────

  loadEtudiantsForCours() {
    const coursId = this.currentNote.coursId;
    console.log('[DEBUG] Chargement étudiants pour cours ID :', coursId);

    if (!coursId) {
      console.warn('[DEBUG] Aucun cours sélectionné → reset étudiants');
      this.etudiantsDisponibles = [];
      this.currentNote.etudiantId = undefined;
      return;
    }

    this.inscriptionService.getEtudiantsByCours(coursId).subscribe({
      next: (inscriptions: EtudiantInscription[]) => {
        console.log('[DEBUG] Réponse API getEtudiantsByCours :', inscriptions);
        console.log('[DEBUG] Nombre d\'étudiants reçus :', inscriptions.length);

        if (inscriptions.length === 0) {
          console.warn('[DEBUG] Aucun étudiant inscrit pour ce cours');
        }

        this.etudiantsDisponibles = inscriptions.map(ins => {
          const nomComplet = `${ins.prenom || ''} ${ins.nom || ''}`.trim();
          console.log('[DEBUG] Étudiant mappé :', { id: ins.etudiantId, nomComplet });
          return {
            id: ins.etudiantId,
            nomComplet: nomComplet || `Étudiant ${ins.etudiantId}`
          };
        });

        console.log('[DEBUG] Liste finale etudiantsDisponibles :', this.etudiantsDisponibles);
      },
      error: (err) => {
        console.error('[DEBUG] ERREUR API getEtudiantsByCours :', err);
        console.error('[DEBUG] Status HTTP :', err.status);
        console.error('[DEBUG] Message erreur :', err.message || err.error?.message);

        this.etudiantsDisponibles = [];
        this.messageService.add({
          severity: 'error',
          summary: 'Erreur',
          detail: `Étudiants non chargés (code ${err.status || 'inconnu'})`
        });
      }
    });
  }

  openAddNoteDialog() {
    this.isEditMode = false;
    this.currentNote = {
      dateEvaluation: new Date().toISOString().split('T')[0],
      valeur: 10,
      typeEvaluation: '',
      commentaire: ''
    };
    this.etudiantsDisponibles = [];
    this.displayEditDialog = true;
  }

  editNote(note: Note) {
    this.isEditMode = true;
    this.currentNote = { ...note };
    this.loadEtudiantsForCours();
    this.displayEditDialog = true;
  }

  saveNote() {
    if (!this.currentNote.coursId || !this.currentNote.etudiantId || !this.currentNote.typeEvaluation) {
      this.messageService.add({ severity: 'warn', summary: 'Attention', detail: 'Champs obligatoires manquants' });
      return;
    }

    this.saving = true;

    const noteToSave: Partial<Note> = {
      ...this.currentNote,
      dateEvaluation: this.currentNote.dateEvaluation || new Date().toISOString().split('T')[0]
    };

    const operation = this.isEditMode && this.currentNote.id
      ? this.noteService.update(this.currentNote.id!, noteToSave as Note)
      : this.noteService.create(noteToSave as Note);

    operation.subscribe({
      next: (saved) => {
        if (this.isEditMode) {
          const index = this.notesList.findIndex(n => n.id === saved.id);
          if (index !== -1) this.notesList[index] = saved;
        } else {
          this.notesList.push(saved);
        }

        this.filteredNotes = [...this.notesList];
        this.groupNotesByCours();
        this.moyenneGenerale = this.calculateMoyenneGenerale();

        this.messageService.add({
          severity: 'success',
          summary: 'Succès',
          detail: this.isEditMode ? 'Note modifiée' : 'Note ajoutée'
        });

        this.displayEditDialog = false;
        this.saving = false;
      },
      error: () => {
        this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Échec de la sauvegarde' });
        this.saving = false;
      }
    });
  }

  resetNoteForm() {
    this.currentNote = {};
    this.etudiantsDisponibles = [];
  }

  // ────────────────────────────────────────────────────────────────
  // SUPPRESSION
  // ────────────────────────────────────────────────────────────────

  deleteNote(note: Note) {
    if (!note.id) return;

    this.confirmationService.confirm({
      message: `Supprimer la note de ${note.etudiantNom || ''} ${note.etudiantPrenom || ''} (${note.valeur}/20) ?`,
      header: 'Confirmation',
      icon: 'pi pi-exclamation-triangle',
      accept: () => {
        this.noteService.delete(note.id!).subscribe({
          next: () => {
            this.notesList = this.notesList.filter(n => n.id !== note.id);
            this.filteredNotes = [...this.notesList];
            this.groupNotesByCours();
            this.moyenneGenerale = this.calculateMoyenneGenerale();
            this.messageService.add({ severity: 'success', summary: 'Succès', detail: 'Note supprimée' });
          },
          error: () => this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Échec suppression' })
        });
      }
    });
  }

  // ────────────────────────────────────────────────────────────────
  // DÉTAILS
  // ────────────────────────────────────────────────────────────────

  viewNote(note: Note) {
    this.selectedNote = { ...note };
    this.displayDetailDialog = true;
  }

  // ────────────────────────────────────────────────────────────────
  // RECHERCHE ET STATISTIQUES
  // ────────────────────────────────────────────────────────────────

  onSearch() {
    if (!this.searchTerm.trim()) {
      this.filteredNotes = [...this.notesList];
    } else {
      const term = this.searchTerm.toLowerCase();
      this.filteredNotes = this.notesList.filter(note =>
        note.etudiantNom?.toLowerCase().includes(term) ||
        note.etudiantPrenom?.toLowerCase().includes(term) ||
        note.coursTitre?.toLowerCase().includes(term) ||
        note.typeEvaluation?.toLowerCase().includes(term)
      );
    }
    this.groupNotesByCours();
    this.moyenneGenerale = this.calculateMoyenneGenerale();
  }

  groupNotesByCours() {
    this.notesByCours = {};
    this.filteredNotes.forEach(note => {
      const cours = note.coursTitre || 'Sans cours';
      if (!this.notesByCours[cours]) this.notesByCours[cours] = [];
      this.notesByCours[cours].push(note);
    });
  }

  calculateMoyenneGenerale(): number {
    if (this.filteredNotes.length === 0) return 0;
    const sum = this.filteredNotes.reduce((acc, n) => acc + n.valeur, 0);
    return Number((sum / this.filteredNotes.length).toFixed(2));
  }

  getMoyenneCours(notes: Note[]): number {
    if (!notes?.length) return 0;
    const sum = notes.reduce((acc, n) => acc + n.valeur, 0);
    return Number((sum / notes.length).toFixed(2));
  }

  getTotalNotes(): number {
    return this.filteredNotes.length;
  }

  getNombreCoursAvecNotes(): number {
    return Object.keys(this.notesByCours).length;
  }

  getMeilleureNote(): number {
    if (!this.filteredNotes.length) return 0;
    return Math.max(...this.filteredNotes.map(n => n.valeur));
  }

  getCoursKeys(): string[] {
    return Object.keys(this.notesByCours);
  }

  getMoyenneClass(moyenne: number): string {
    if (moyenne >= 16) return 'moyenne-excellente';
    if (moyenne >= 14) return 'moyenne-bien';
    if (moyenne >= 10) return 'moyenne-passable';
    return 'moyenne-insuffisante';
  }

  getNoteClass(valeur: number): string {
    if (valeur >= 16) return 'note-excellent';
    if (valeur >= 14) return 'note-bien';
    if (valeur >= 10) return 'note-moyen';
    return 'note-insuffisant';
  }

  getTypeEvaluationLabel(type: string | undefined): string {
    const labels: { [key: string]: string } = {
      'EXAMEN': 'Examen',
      'CONTROLE': 'Contrôle',
      'CONTROLE_CONTINU': 'Contrôle Continu',
      'DEVOIR': 'Devoir',
      'PROJET': 'Projet',
      'TP': 'TP'
    };
    return labels[type || ''] || type || '';
  }
}