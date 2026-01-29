import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FormateurMesCoursComponent } from './formateur-mes-cours.component';

describe('FormateurMesCoursComponent', () => {
  let component: FormateurMesCoursComponent;
  let fixture: ComponentFixture<FormateurMesCoursComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [FormateurMesCoursComponent]
    });
    fixture = TestBed.createComponent(FormateurMesCoursComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
