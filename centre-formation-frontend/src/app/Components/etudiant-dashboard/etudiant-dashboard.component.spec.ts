import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EtudiantDashboardComponent } from './etudiant-dashboard.component';

describe('EtudiantDashboardComponent', () => {
  let component: EtudiantDashboardComponent;
  let fixture: ComponentFixture<EtudiantDashboardComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [EtudiantDashboardComponent]
    });
    fixture = TestBed.createComponent(EtudiantDashboardComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
