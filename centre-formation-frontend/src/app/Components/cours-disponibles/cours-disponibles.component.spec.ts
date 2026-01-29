import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CoursDisponiblesComponent } from './cours-disponibles.component';

describe('CoursDisponiblesComponent', () => {
  let component: CoursDisponiblesComponent;
  let fixture: ComponentFixture<CoursDisponiblesComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [CoursDisponiblesComponent]
    });
    fixture = TestBed.createComponent(CoursDisponiblesComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
