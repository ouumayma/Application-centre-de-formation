import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FormateurEtudiantsCoursComponent } from './formateur-etudiants-cours.component';

describe('FormateurEtudiantsCoursComponent', () => {
  let component: FormateurEtudiantsCoursComponent;
  let fixture: ComponentFixture<FormateurEtudiantsCoursComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [FormateurEtudiantsCoursComponent]
    });
    fixture = TestBed.createComponent(FormateurEtudiantsCoursComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
