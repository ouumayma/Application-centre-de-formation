import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ProfileService } from '../../Services/profile.service';
import { AuthService } from '../../Services/auth.service';

@Component({
  selector: 'app-profile',
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.css'] // ✅ correction
})
export class ProfileComponent implements OnInit {
  profileForm!: FormGroup;
  role!: string;
  userId!: number;
  message = '';
  error = '';

  constructor(
    private fb: FormBuilder,
    private profileService: ProfileService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.initForm(); // ⚠️ IMPORTANT

    const user = this.authService.getUser();
    this.userId = user.id;
    this.role = user.role;

    if (this.role === 'ETUDIANT') {
      this.profileService.getMyStudentProfile(this.userId).subscribe({
        next: (res: any) => this.profileForm.patchValue(res),
        error: (err: any) => console.error(err)
      });
    }

    if (this.role === 'FORMATEUR') {
      this.profileService.getMyFormateurProfile(this.userId).subscribe({
        next: (res: any) => this.profileForm.patchValue(res),
        error: (err: any) => console.error(err)
      });
    }
  }

  initForm(): void {
    this.profileForm = this.fb.group({
      nom: ['', Validators.required],
      prenom: ['', Validators.required],
      telephone: [''],
      adresse: [''],
      ancienMotDePasse: [''],
      nouveauMotDePasse: ['']
    });
  }

submit(): void {
  const formValue = this.profileForm.value;
  const data: any = {};

  Object.keys(formValue).forEach((key) => {
    if (formValue[key]) data[key] = formValue[key];
  });

  if (this.role === 'ETUDIANT') {
    this.profileService.updateEtudiantProfil(this.userId, data).subscribe({
      next: (res: any) => this.message = res.message, // ✅ CORRIGÉ
      error: (err: any) => this.error = err.error?.message || 'Erreur mise à jour'
    });
  }

  if (this.role === 'FORMATEUR') {
    this.profileService.updateFormateurProfil(this.userId, data).subscribe({
      next: (res: any) => this.message = res.message, // ✅ CORRIGÉ
      error: (err: any) => this.error = err.error?.message || 'Erreur mise à jour'
    });
  }
}

}
