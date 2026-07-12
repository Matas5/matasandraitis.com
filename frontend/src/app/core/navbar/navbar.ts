import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
    selector: 'navbar',
    imports: [RouterLink],
    standalone: true,
    templateUrl: './navbar.html',
    styleUrl: './navbar.css',
})
export class Navbar{}