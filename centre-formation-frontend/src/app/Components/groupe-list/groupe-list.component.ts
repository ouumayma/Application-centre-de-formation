import { Component, OnInit } from '@angular/core';
import { MessageService, ConfirmationService } from 'primeng/api';
import { GroupeService } from 'src/app/Services/groupe.service';
import { Groupe } from 'src/Models/Groupe';

@Component({
  selector: 'app-groupe-list',
  templateUrl: './groupe-list.component.html',
  styleUrls: ['./groupe-list.component.css'],
  providers: [MessageService, ConfirmationService]
})
export class GroupeListComponent implements OnInit {

  groupes: Groupe[] = [];
  filteredGroupes: Groupe[] = [];   // ← liste filtrée
  searchTerm: string = '';          // ← valeur du champ de recherche
  loading = true;

  constructor(
    private groupeService: GroupeService,
    private messageService: MessageService,
    private confirmationService: ConfirmationService
  ) {}

  ngOnInit(): void {
    this.chargerGroupes();
  }

  chargerGroupes(): void {
    this.loading = true;
    this.groupeService.getAll().subscribe({
      next: (data) => {
        this.groupes = data || [];
        this.filteredGroupes = [...this.groupes]; // copie initiale
        this.loading = false;
      },
      error: (err) => {
        this.messageService.add({
          severity: 'error',
          summary: 'Erreur',
          detail: 'Impossible de charger les groupes'
        });
        this.loading = false;
        console.error(err);
      }
    });
  }

  // Filtre en temps réel
  onSearch(): void {
    const term = this.searchTerm.toLowerCase().trim();

    if (!term) {
      this.filteredGroupes = [...this.groupes];
      return;
    }

    this.filteredGroupes = this.groupes.filter(groupe =>
      groupe.code?.toLowerCase().includes(term) ||
      groupe.nom?.toLowerCase().includes(term) ||
      groupe.etudiantsNoms?.some(nom => nom.toLowerCase().includes(term))
    );
  }

  // Les autres méthodes (voir, editer, supprimer, ajouter) restent identiques
  voirGroupe(groupe: Groupe)    { console.log('Voir', groupe); }
  editerGroupe(groupe: Groupe)  { console.log('Éditer', groupe); }
  ajouterGroupe()               { console.log('Ajouter nouveau groupe'); }

  confirmerSuppression(groupe: Groupe): void {
    // ... ton code de confirmation et suppression ...

  }
  // Ajoutez cette méthode dans votre component
getTotalStudents(): number {
  return this.filteredGroupes.reduce((total, groupe) => {
    return total + (groupe.etudiantsNoms?.length || 0);
  }, 0);
}
}