import { Component, signal } from '@angular/core';
import { RouterOutlet, RouterLinkWithHref, RouterLink } from '@angular/router';
import { Register } from './register/register';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Empdetails } from "./empdetails/empdetails";

@Component({
  selector: 'app-root',
  imports: [ RouterOutlet, RouterLink],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('abhishek');
}
