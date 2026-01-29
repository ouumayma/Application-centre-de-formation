// src/app/app-routing.module.ts
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

// Composants
import { VitrineComponent } from './Components/vitrine/vitrine.component';
import { LoginComponent } from './login/login.component';
import { EtudiantDashboardComponent } from './Components/etudiant-dashboard/etudiant-dashboard.component';
import { EtudiantListComponent } from './Components/etudiant/etudiant.component';
import { EtudiantFormComponent } from './Components/etudiant-form/etudiant-form.component';
import { CoursListComponent } from './Components/cours/cours.component';
import { FormateurDashboardComponent } from './Components/formateur-dashboard/formateur-dashboard.component';
import { CoursDisponiblesComponent } from './Components/cours-disponibles/cours-disponibles.component';
import { CoursFormateurListComponent } from './Components/formateur-mes-cours/formateur-mes-cours.component';
import { GroupeListComponent } from './Components/groupe-list/groupe-list.component';
import { EtudiantNotesComponent } from './Components/etudiant-notes/etudiant-notes.component';
// import { FormateurNotesComponent } from './Components/formateur-notes/formateur-notes.component';

// Guard
import { AuthGuard } from './gards/auth.gard';
import { NotesListComponent } from './Components/note/note.component';
import { ProfileComponent } from './Components/profile/profile.component';

const routes: Routes = [
  // Page vitrine comme page d'accueil
  { path: '', component: VitrineComponent },
  { path: 'login', component: LoginComponent },

  // Routes Admin
  {
    path: 'admin',
    canActivateChild: [AuthGuard],
    data: { roles: ['ADMIN'] },
    children: [
      { path: 'dashboard', component: EtudiantDashboardComponent },
      { path: 'etudiants', component: EtudiantListComponent },
      { path: 'etudiants/new', component: EtudiantFormComponent },
      { path: 'etudiants/edit/:id', component: EtudiantFormComponent },
      { path: 'cours', component: CoursListComponent },
      { path: 'formateurs', component: EtudiantListComponent }, // TODO: FormateurListComponent
      { path: 'inscriptions', component: EtudiantListComponent }, // TODO: InscriptionListComponent
      { path: 'notes', component: EtudiantListComponent }, // TODO: NoteListComponent
      { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
    ],
  },

  // Routes Formateur
  {
    path: 'formateur',
    canActivateChild: [AuthGuard],
    data: { roles: ['FORMATEUR'] },
    children: [
      { path: 'dashboard', component: FormateurDashboardComponent },
      { path: 'mes-cours', component: CoursFormateurListComponent },
      { path: 'cours', component: CoursListComponent },
      // { path: 'cours/:id/notes', component: FormateurNotesComponent },
      { path: 'cours/:id/etudiants', component: EtudiantListComponent },
      // { path: 'saisir-notes', component: FormateurNotesComponent },
      { path: 'groupes', component: GroupeListComponent },
      { path: 'notes', component: NotesListComponent },
      { path: 'profil', component: ProfileComponent },

      { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
    ],
  },

  // Routes Étudiant
  {
    path: 'etudiant',
    canActivateChild: [AuthGuard],
    data: { roles: ['ETUDIANT'] },
    children: [
      { path: 'dashboard', component: EtudiantDashboardComponent },
      { path: 'cours', component: EtudiantDashboardComponent },
      { path: 'cours-disponibles', component: CoursDisponiblesComponent },
      { path: 'mes-notes', component: EtudiantNotesComponent },
      { path: 'profil', component: ProfileComponent },

      { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
    ],
  },

  // Redirection pour toutes les routes inconnues
  { path: '**', redirectTo: '' },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
