// Hands-On 5: CourseService with Dependency Injection
import { Injectable, signal, computed } from '@angular/core';
import { Course } from '../models/course.model';

@Injectable({ providedIn: 'root' })
export class CourseService {

  // Hands-On 10: Angular Signals for State Management
  private coursesSignal = signal<Course[]>([
    { id: 1, title: 'Angular Fundamentals', description: 'Learn core Angular concepts', instructor: 'Dr. Kumar', durationHours: 40, enrolled: false, rating: 4.5 },
    { id: 2, title: 'Spring Boot Microservices', description: 'Build microservices with Spring Boot 3', instructor: 'Prof. Sharma', durationHours: 50, enrolled: true, rating: 4.8 },
    { id: 3, title: 'Data Structures & Algorithms', description: 'Master DSA with Java', instructor: 'Dr. Patel', durationHours: 60, enrolled: false, rating: 4.2 },
    { id: 4, title: 'PL/SQL Programming', description: 'Database programming with Oracle PL/SQL', instructor: 'Prof. Gupta', durationHours: 30, enrolled: true, rating: 4.0 },
    { id: 5, title: 'DevOps & Docker', description: 'CI/CD pipelines and containerization', instructor: 'Dr. Singh', durationHours: 35, enrolled: false, rating: 4.7 },
  ]);

  readonly courses = this.coursesSignal.asReadonly();
  readonly enrolledCount = computed(() => this.coursesSignal().filter(c => c.enrolled).length);
  readonly totalCourses = computed(() => this.coursesSignal().length);

  getCourses(): Course[] {
    return this.coursesSignal();
  }

  getCourseById(id: number): Course | undefined {
    return this.coursesSignal().find(c => c.id === id);
  }

  toggleEnrollment(courseId: number): void {
    this.coursesSignal.update(courses =>
      courses.map(c => c.id === courseId ? { ...c, enrolled: !c.enrolled } : c)
    );
  }

  addCourse(course: Course): void {
    this.coursesSignal.update(courses => [...courses, course]);
  }
}
