import { Component, OnInit, ViewChild } from '@angular/core';
import { NgForm } from '@angular/forms';
import { ConfirmationService, MessageService } from 'primeng/api';
import { AuthService } from 'src/app/Services/auth.service';
import { CoursService } from 'src/app/Services/cours.service';
import { FormateurService } from 'src/app/Services/formateur.service';
import { Cours } from 'src/Models/Cours';

@Component({
  selector: 'app-mes-cours',
  templateUrl: './formateur-mes-cours.component.html',
  styleUrls: ['./formateur-mes-cours.component.css'],
  providers: [ConfirmationService, MessageService]
})
export class CoursFormateurListComponent implements OnInit {

  @ViewChild('editForm') editForm!: NgForm;   // ← ajoute cette ligne
  coursList: Cours[] = [];
  loading = false;

  // Détails
  displayDetailDialog = false;
  selectedCours: Cours | null = null;

  // Édition
  displayEditDialog = false;
  coursToEdit: Partial<Cours> | null = null;

  constructor(
    private coursService: CoursService,
    private formateurService: FormateurService,
    private authService: AuthService,
    private confirmationService: ConfirmationService,
    private messageService: MessageService
  ) { }

  ngOnInit(): void {
    const user = this.authService.getCurrentUser();
    if (user?.id) {
      this.loadFormateurAndCours(user.id);
    }
  }

  loadFormateurAndCours(userId: number) {
    this.loading = true;
    this.formateurService.getByUserId(userId).subscribe({
      next: (formateur) => {
        if (formateur && formateur.id) {
          // Now we have the correct formateurId
          this.loadCours(formateur.id);
        } else {
          this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Formateur introuvable pour cet utilisateur' });
          this.loading = false;
        }
      },
      error: () => {
        this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Impossible de récupérer le profil formateur' });
        this.loading = false;
      }
    });
  }

  loadCours(formateurId: number) {
    // this.loading = true; // Already loading
    this.coursService.getByFormateur(formateurId).subscribe({
      next: (cours) => {
        this.coursList = cours;
        this.loading = false;
      },
      error: () => {
        this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Impossible de charger les cours' });
        this.loading = false;
      }
    });
  }

  showDetailDialog(cours: Cours) {
    this.selectedCours = { ...cours };
    this.displayDetailDialog = true;
  }

  editCours(cours: Cours) {
    this.coursToEdit = { ...cours };
    this.displayEditDialog = true;
  }

  // Pour créer un nouveau cours (si tu ajoutes un bouton "Nouveau cours")
  openNewCours() {
    this.coursToEdit = {
      code: '',
      titre: '',
      description: '',
      nbHeures: 30,
      coefficient: 1
      // ajouter formateurId si ton backend l'attend dans le POST
    };
    this.displayEditDialog = true;
  }

  saveCours() {
    if (!this.coursToEdit) return;

    this.loading = true;

    const operation = this.coursToEdit.id
      ? this.coursService.update(this.coursToEdit.id, this.coursToEdit)
      : this.coursService.create(this.coursToEdit);

    operation.subscribe({
      next: (savedCours) => {
        if (this.coursToEdit?.id) {
          // Mise à jour
          const index = this.coursList.findIndex(c => c.id === savedCours.id);
          if (index !== -1) this.coursList[index] = savedCours;
          this.messageService.add({ severity: 'success', summary: 'Succès', detail: 'Cours modifié' });
        } else {
          // Création
          this.coursList = [...this.coursList, savedCours];
          this.messageService.add({ severity: 'success', summary: 'Succès', detail: 'Cours créé' });
        }

        this.displayEditDialog = false;
        this.coursToEdit = null;
        this.loading = false;
      },
      error: () => {
        this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Échec de la sauvegarde' });
        this.loading = false;
      }
    });
  }

  confirmDelete(cours: Cours) {
    this.confirmationService.confirm({
      message: `Supprimer définitivement <b>${cours.titre}</b> ?`,
      header: 'Confirmation de suppression',
      icon: 'pi pi-exclamation-triangle',
      accept: () => this.deleteCours(cours)
    });
  }

  deleteCours(cours: Cours) {
    if (!cours.id) return;

    this.loading = true;
    this.coursService.delete(cours.id).subscribe({
      next: () => {
        this.coursList = this.coursList.filter(c => c.id !== cours.id);
        this.messageService.add({ severity: 'success', summary: 'Succès', detail: 'Cours supprimé' });
        this.loading = false;
      },
      error: () => {
        this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Échec de la suppression' });
        this.loading = false;
      }
    });
  }

  resetEditForm() {
    this.coursToEdit = null;
  }
}