import { Component, signal } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';

import { Navbar } from './core/navbar/navbar';
import { Header } from './core/header/header';
import { Home } from './core/home/home';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Navbar, Header, Home],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {

}
