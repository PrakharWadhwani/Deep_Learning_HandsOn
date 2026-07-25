// Hands-On 3: Course List Page with Control Flow Directives
import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CourseService } from '../../services/course.service';
import { CourseCardComponent } from '../../components/course-card/course-card.component';
import { CourseFilterPipe } from '../../pipes/course.pipes';
import { Course } from '../../models/course.model';

@Component({
  selector: 'app-course-list',
  standalone: true,
  imports: [CommonModule, FormsModule, CourseCardComponent, CourseFilterPipe],
  template: `
    <div class="course-list-page">
      <div class="toolbar">
        <input type="text" [(ngModel)]="searchTerm" placeholder="Search courses..." class="search-input" />
        <span class="count">Showing {{ (courses | courseFilter:searchTerm).length }} of {{ courses.length }} courses</span>
      </div>

      <div class="grid" *ngIf="courses.length > 0; else noCourses">
        <app-course-card
          *ngFor="let course of courses | courseFilter:searchTerm; trackBy: trackById"
          [course]="course"
          (enrollToggle)="onToggleEnroll($event)"
        ></app-course-card>
      </div>

      <ng-template #noCourses>
        <p class="empty">No courses available.</p>
      </ng-template>
    </div>
  `,
  styles: [`
    .course-list-page { padding: 24px; max-width: 1100px; margin: 0 auto; }
    .toolbar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
    .search-input { padding: 10px 16px; border: 1px solid #ddd; border-radius: 8px; width: 300px; font-size: 0.95rem; }
    .count { color: #888; font-size: 0.9rem; }
    .grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(320px, 1fr)); gap: 20px; }
    .empty { text-align: center; color: #999; font-size: 1.1rem; margin-top: 40px; }
  `]
})
export class CourseListComponent {
  courses: Course[] = [];
  searchTerm = '';

  constructor(private courseService: CourseService) {
    this.courses = this.courseService.getCourses();
  }

  onToggleEnroll(courseId: number): void {
    this.courseService.toggleEnrollment(courseId);
    this.courses = this.courseService.getCourses();
  }

  trackById(index: number, course: Course): number {
    return course.id;
  }
}
