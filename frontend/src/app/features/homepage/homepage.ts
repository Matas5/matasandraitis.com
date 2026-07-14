import { Component, signal } from '@angular/core';
import { Greeting } from '../greeting/greeting';
import { Counter } from '../counter/counter';

@Component({
    selector: 'homepage',
    imports: [Greeting, Counter],
    standalone: true,
    templateUrl: './homepage.html',
})
export class Homepage {
    myvar = signal("Cia yra mano signal kintamasis");
    myvar2 = 'Cia mano ne signal kintamasis'

    homeMessage = signal("Hello, passing a message!");

    keyUpHandler(event: KeyboardEvent) {
        console.log(`user pressed the ${event.key} key`);
    }
} 