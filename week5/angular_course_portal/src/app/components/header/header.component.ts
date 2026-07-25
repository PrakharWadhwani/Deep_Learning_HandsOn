// Hands-On 1 & 2: Header Component with Interpolation and Property Binding
import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-header',
  standalone: true,
  imports: [CommonModule],
  template: `
    <header class="portal-header">
      <h1>{{ portalTitle }}</h1>
      <p>Welcome, {{ studentName }}! | Enrolled: {{ enrolledCount }} courses</p>
    </header>
  `,
  styles: [`
    .portal-header {
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      color: white; padding: 20px 30px; text-align: center;
    }
    .portal-header h1 { margin: 0; font-size: 1.8rem; }
    .portal-header p { margin: 5px 0 0; font-size: 0.95rem; opacity: 0.9; }
  `]
})
export class HeaderComponent {
  @Input() portalTitle = 'Student Course Portal';
  @Input() studentName = 'Student';
  @Input() enrolledCount = 0;
}
