import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-error-banner',
  standalone: true,
  imports: [CommonModule],
  template: `<div *ngIf="message" class="alert alert-danger" role="alert">{{ message }}</div>`
})
export class ErrorBannerComponent {
  @Input() message = '';
}