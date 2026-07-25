// Root App Component
import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { HeaderComponent } from './components/header/header.component';
import { CourseService } from './services/course.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, RouterModule, HeaderComponent],
  template: `
    <app-header
      [portalTitle]="'Student Course Portal'"
      [studentName]="'Prakhar Wadhwani'"
      [enrolledCount]="courseService.enrolledCount()"
    ></app-header>
    <nav class="main-nav">
      <a routerLink="/courses" routerLinkActive="active">Courses</a>
      <a routerLink="/register" routerLinkActive="active">Register</a>
    </nav>
    <router-outlet></router-outlet>
  `,
  styles: [`
    .main-nav { display: flex; gap: 16px; padding: 12px 30px; background: #f5f5f5; border-bottom: 1px solid #e0e0e0; }
    .main-nav a { text-decoration: none; color: #555; padding: 6px 12px; border-radius: 6px; font-size: 0.95rem; }
    .main-nav a.active { background: #667eea; color: white; }
  `]
})
export class AppComponent {
  constructor(public courseService: CourseService) {}
}
