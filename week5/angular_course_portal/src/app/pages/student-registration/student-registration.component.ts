// Hands-On 7: Student Registration with Reactive Forms & Validators
import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-student-registration',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  template: `
    <div class="registration-page">
      <h2>Student Registration</h2>
      <form [formGroup]="registrationForm" (ngSubmit)="onSubmit()">
        <div class="form-group">
          <label for="name">Full Name</label>
          <input id="name" formControlName="name" type="text" />
          <div class="error" *ngIf="registrationForm.get('name')?.invalid && registrationForm.get('name')?.touched">
            Name is required (min 3 characters).
          </div>
        </div>

        <div class="form-group">
          <label for="email">Email Address</label>
          <input id="email" formControlName="email" type="email" />
          <div class="error" *ngIf="registrationForm.get('email')?.invalid && registrationForm.get('email')?.touched">
            Valid email is required.
          </div>
        </div>

        <div class="form-group">
          <label for="phone">Phone Number</label>
          <input id="phone" formControlName="phone" type="tel" />
        </div>

        <div class="form-group">
          <label for="course">Preferred Course</label>
          <select id="course" formControlName="course">
            <option value="">-- Select Course --</option>
            <option value="angular">Angular Fundamentals</option>
            <option value="springboot">Spring Boot Microservices</option>
            <option value="dsa">Data Structures & Algorithms</option>
            <option value="plsql">PL/SQL Programming</option>
            <option value="devops">DevOps & Docker</option>
          </select>
          <div class="error" *ngIf="registrationForm.get('course')?.invalid && registrationForm.get('course')?.touched">
            Please select a course.
          </div>
        </div>

        <button type="submit" [disabled]="registrationForm.invalid">Register</button>
      </form>

      <div class="success" *ngIf="submitted">
        Registration submitted successfully for {{ submittedName }}!
      </div>
    </div>
  `,
  styles: [`
    .registration-page { max-width: 500px; margin: 30px auto; padding: 24px; }
    h2 { color: #333; margin-bottom: 20px; }
    .form-group { margin-bottom: 16px; }
    label { display: block; margin-bottom: 4px; color: #555; font-size: 0.9rem; }
    input, select { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 6px; font-size: 0.95rem; }
    input:focus, select:focus { outline: none; border-color: #667eea; box-shadow: 0 0 0 3px rgba(102,126,234,0.15); }
    .error { color: #e53935; font-size: 0.8rem; margin-top: 4px; }
    button { width: 100%; padding: 12px; background: #667eea; color: #fff; border: none; border-radius: 8px; font-size: 1rem; cursor: pointer; }
    button:disabled { background: #ccc; cursor: not-allowed; }
    .success { margin-top: 16px; padding: 12px; background: #e8f5e9; color: #2e7d32; border-radius: 8px; text-align: center; }
  `]
})
export class StudentRegistrationComponent {
  registrationForm: FormGroup;
  submitted = false;
  submittedName = '';

  constructor(private fb: FormBuilder) {
    this.registrationForm = this.fb.group({
      name: ['', [Validators.required, Validators.minLength(3)]],
      email: ['', [Validators.required, Validators.email]],
      phone: [''],
      course: ['', Validators.required]
    });
  }

  onSubmit(): void {
    if (this.registrationForm.valid) {
      this.submittedName = this.registrationForm.value.name;
      this.submitted = true;
      console.log('Registration Data:', this.registrationForm.value);
      this.registrationForm.reset();
    }
  }
}
