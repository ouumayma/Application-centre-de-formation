import { BrowserModule } from '@angular/platform-browser';
import { HTTP_INTERCEPTORS, HttpClientModule } from '@angular/common/http';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { EtudiantListComponent } from './Components/etudiant/etudiant.component';
import { FormateurComponent } from './Components/formateur/formateur.component';
import { CoursListComponent } from './Components/cours/cours.component';
import { InscriptionComponent } from './Components/inscription/inscription.component';
import { NotesListComponent } from './Components/note/note.component';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
// import { SidebarComponent } from './Layout/sidebar/sidebar.component';
import { SidebarModule } from 'primeng/sidebar';
import { TableModule } from 'primeng/table';
import { ButtonModule } from 'primeng/button';
import { DialogModule } from 'primeng/dialog';
import { FormsModule } from '@angular/forms';
import { ToastModule } from 'primeng/toast';
import { ConfirmDialogModule } from 'primeng/confirmdialog';
import { TooltipModule } from 'primeng/tooltip';
import { RippleModule } from 'primeng/ripple';
import { AnimateOnScrollModule } from 'primeng/animateonscroll';
import { VitrineComponent } from './Components/vitrine/vitrine.component';
import { CardModule } from 'primeng/card';
import { NgModule } from '@angular/core';
import { LoginComponent } from './login/login.component';
import { NavbarComponent } from './Components/navbar/navbar.component';
import { EtudiantFormComponent } from './Components/etudiant-form/etudiant-form.component';
import { EtudiantDashboardComponent } from './Components/etudiant-dashboard/etudiant-dashboard.component';
import { FormateurCoursFormComponent } from './Components/formateur-cours-form/formateur-cours-form.component';
import { FormateurEtudiantsCoursComponent } from './Components/formateur-etudiants-cours/formateur-etudiants-cours.component';
import { FormateurDashboardComponent } from './Components/formateur-dashboard/formateur-dashboard.component';
// import { FormateurNotesComponent } from './Components/formateur-notes/formateur-notes.component';
import { CoursDisponiblesComponent } from './Components/cours-disponibles/cours-disponibles.component';
import { MessageModule } from 'primeng/message';
import { PasswordModule } from 'primeng/password';
import { CoursFormateurListComponent } from './Components/formateur-mes-cours/formateur-mes-cours.component';
import { AuthInterceptor } from './Interceptors/Auth.Interceptor';
import { GroupeListComponent } from './Components/groupe-list/groupe-list.component';
import { EtudiantNotesComponent } from './Components/etudiant-notes/etudiant-notes.component'; // ← À AJOUTER
// import { LoginComponent } from './login/login.component';
import { TagModule } from 'primeng/tag';
import { MessageService } from 'primeng/api'; // ← À IMPORTER
import { DropdownModule } from 'primeng/dropdown';
import { InputNumberModule } from 'primeng/inputnumber';
import { CalendarModule } from 'primeng/calendar';

import { ProgressSpinnerModule } from 'primeng/progressspinner';
import { ProfileComponent } from './Components/profile/profile.component';

import { ReactiveFormsModule } from '@angular/forms';

import { QuizGeneratorComponent } from './Components/quiz-generator/quiz-generator.component';
import { InputTextModule } from 'primeng/inputtext';

@NgModule({
  declarations: [
    AppComponent,
    EtudiantListComponent,
    FormateurComponent,
    CoursListComponent,
    InscriptionComponent,
    NotesListComponent,
    // SidebarComponent,
    VitrineComponent,
    LoginComponent,
    NavbarComponent,
    EtudiantFormComponent,
    EtudiantDashboardComponent,
    FormateurCoursFormComponent,
    FormateurEtudiantsCoursComponent,
    FormateurDashboardComponent,
    // FormateurNotesComponent,
    CoursDisponiblesComponent,
    CoursFormateurListComponent,
    GroupeListComponent,
    EtudiantNotesComponent,
    ProfileComponent,
    QuizGeneratorComponent
    // LoginComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    BrowserAnimationsModule,
    FormsModule,
    SidebarModule,
    TableModule,
    ButtonModule,
    DialogModule,
    ToastModule,
    ConfirmDialogModule,
    TooltipModule,
    RippleModule,
    AnimateOnScrollModule,
    CardModule,
    MessageModule,
    PasswordModule,
    ProgressSpinnerModule,
    TagModule,
    DialogModule,
    InputNumberModule,
    CalendarModule,
    DropdownModule,
    ReactiveFormsModule,
    InputTextModule
    // ← OBLIGATOIRE ici !
  ],
  providers: [
    { provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor, multi: true },
    MessageService,
  ],
  bootstrap: [AppComponent],
})
export class AppModule { }
