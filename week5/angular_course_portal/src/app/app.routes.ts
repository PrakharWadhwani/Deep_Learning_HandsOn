// Hands-On 6: Angular Routes Configuration
import { Routes } from '@angular/router';
import { CourseListComponent } from './pages/course-list/course-list.component';
import { StudentRegistrationComponent } from './pages/student-registration/student-registration.component';

export const routes: Routes = [
  { path: '', redirectTo: '/courses', pathMatch: 'full' },
  { path: 'courses', component: CourseListComponent },
  { path: 'register', component: StudentRegistrationComponent },
  { path: '**', redirectTo: '/courses' }
];
