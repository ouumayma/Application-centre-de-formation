import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { CoursService } from 'src/app/Services/cours.service';
import { Cours } from 'src/Models/Cours';

@Component({
  selector: 'app-cours-list',
  templateUrl: './cours.component.html',
  styleUrls: ['./cours.component.css']
})
export class CoursListComponent implements OnInit {
  coursList: Cours[] = [];
  selectedCours?: Cours;

  constructor(
    private coursService: CoursService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.loadCours();
  }

  loadCours() {
    this.coursService.getAll().subscribe(data => this.coursList = data);
  }

  editCours(cours: Cours) {
    this.router.navigate(['/cours/edit', cours.id]);
  }

  deleteCours(cours: Cours) {
    if (confirm(`Voulez-vous vraiment supprimer le cours ${cours.titre} ?`)) {
      this.coursService.delete(cours.id!).subscribe(() => this.loadCours());
    }
  }

  viewNotes(cours: Cours) {
    this.router.navigate(['/cours/notes', cours.id]);
  }
}
