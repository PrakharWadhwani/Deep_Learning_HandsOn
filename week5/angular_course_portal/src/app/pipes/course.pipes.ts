// Hands-On 9: Custom Pipes
import { Pipe, PipeTransform } from '@angular/core';

@Pipe({ name: 'duration', standalone: true })
export class DurationPipe implements PipeTransform {
  transform(hours: number): string {
    if (hours < 1) return `${Math.round(hours * 60)} mins`;
    const h = Math.floor(hours);
    const m = Math.round((hours - h) * 60);
    return m > 0 ? `${h}h ${m}m` : `${h}h`;
  }
}

@Pipe({ name: 'courseFilter', standalone: true })
export class CourseFilterPipe implements PipeTransform {
  transform(courses: any[], searchTerm: string): any[] {
    if (!searchTerm || searchTerm.trim() === '') return courses;
    return courses.filter(c =>
      c.title.toLowerCase().includes(searchTerm.toLowerCase()) ||
      c.instructor.toLowerCase().includes(searchTerm.toLowerCase())
    );
  }
}
