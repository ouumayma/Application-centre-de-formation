import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FormateurCoursFormComponent } from './formateur-cours-form.component';

describe('FormateurCoursFormComponent', () => {
  let component: FormateurCoursFormComponent;
  let fixture: ComponentFixture<FormateurCoursFormComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [FormateurCoursFormComponent]
    });
    fixture = TestBed.createComponent(FormateurCoursFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
