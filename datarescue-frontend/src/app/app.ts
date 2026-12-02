
// import { Component, signal } from '@angular/core';
// import { RouterOutlet } from '@angular/router';
// import { Chatbot } from './chatbot/chatbot';

// @Component({
//   selector: 'app-root',
//   standalone: true,
//   imports: [RouterOutlet, Chatbot],
//   templateUrl: './app.html',
// })
// export class App {
//   protected readonly title = signal('datarescue-frontend');
// }







import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterOutlet } from '@angular/router';
import { Chatbot } from './chatbot/chatbot';
import { AuthService, AuthUser } from './services/auth.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, Chatbot, CommonModule],
  templateUrl: './app.html',
})
export class App {
  constructor(
    public authService: AuthService,
    private router: Router
  ) {}

  get currentUser(): AuthUser | null {
    return this.authService.getCurrentUser();
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
