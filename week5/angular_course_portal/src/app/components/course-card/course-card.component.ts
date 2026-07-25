// Hands-On 2 & 4: Course Card with @Input/@Output and Event Binding
import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { Course } from '../../models/course.model';
import { DurationPipe } from '../../pipes/course.pipes';

@Component({
  selector: 'app-course-card',
  standalone: true,
  imports: [CommonModule, RouterModule, DurationPipe],
  template: `
    <div class="course-card" [class.enrolled]="course.enrolled">
      <div class="card-header">
        <h3>{{ course.title }}</h3>
        <span class="rating">★ {{ course.rating }}</span>
      </div>
      <p class="description">{{ course.description }}</p>
      <p class="instructor">Instructor: <strong>{{ course.instructor }}</strong></p>
      <p class="duration">Duration: {{ course.durationHours | duration }}</p>
      <div class="card-actions">
        <button (click)="onEnrollToggle()" [class.unenroll]="course.enrolled">
          {{ course.enrolled ? 'Unenroll' : 'Enroll Now' }}
        </button>
        <a [routerLink]="['/courses', course.id]">View Details →</a>
      </div>
    </div>
  `,
  styles: [`
    .course-card { background: #fff; border-radius: 12px; padding: 20px; box-shadow: 0 2px 12px rgba(0,0,0,0.08); transition: transform 0.2s; }
    .course-card:hover { transform: translateY(-4px); box-shadow: 0 6px 20px rgba(0,0,0,0.12); }
    .course-card.enrolled { border-left: 4px solid #4caf50; }
    .card-header { display: flex; justify-content: space-between; align-items: center; }
    .card-header h3 { margin: 0; color: #333; font-size: 1.1rem; }
    .rating { color: #ff9800; font-weight: bold; }
    .description { color: #666; font-size: 0.9rem; margin: 8px 0; }
    .instructor, .duration { color: #888; font-size: 0.85rem; margin: 4px 0; }
    .card-actions { display: flex; justify-content: space-between; align-items: center; margin-top: 12px; }
    button { padding: 8px 16px; border: none; border-radius: 6px; background: #667eea; color: white; cursor: pointer; font-size: 0.85rem; }
    button.unenroll { background: #e53935; }
    a { color: #667eea; text-decoration: none; font-size: 0.85rem; }
  `]
})
export class CourseCardComponent {
  @Input() course!: Course;
  @Output() enrollToggle = new EventEmitter<number>();

  onEnrollToggle(): void {
    this.enrollToggle.emit(this.course.id);
  }
}
