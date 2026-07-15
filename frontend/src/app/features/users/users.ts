import { Component, inject, OnInit, signal, Signal } from '@angular/core';
import { userservice } from './userservice';
import { usersDTO } from '../../models/users.dto';

@Component({
    selector: 'users',
    standalone: true,
    templateUrl: './users.html'
})
export class Users implements OnInit{ // on init, kai atidarom sita componenta parrunina
    userservice = inject(userservice);

    users: Array<usersDTO> = [];

    users2 = signal<usersDTO[]>([]);

    successFunction = (receivedUsers: usersDTO[]) => { // funkcija gauna parametra received users of type usersDTO array
        console.log('Received users:', receivedUsers);
        this.users2.set(receivedUsers);
    }

    failureFunction = (error: unknown) => { 
        console.log('Failed to load users: ', error);
    }

    ngOnInit() {
        this.userservice.getUsersAPI().subscribe({  // vykdomos dvi funkcijos: next ir error (data arrives or doesn't)
            next: this.successFunction,
            error: this.failureFunction
        });
    };
}
