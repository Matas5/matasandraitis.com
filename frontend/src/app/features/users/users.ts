import { Component, inject, OnInit, signal, Signal } from '@angular/core';
import { userservice } from './userservice';
import { usersDTO } from '../../models/users.dto';

@Component({
    selector: 'users',
    standalone: true,
    templateUrl: './users.html',
    styleUrl: './users.css'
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

    loadUsers() {
        console.log('Load users was called');
        this.userservice.getUsersAPI().subscribe({  // vykdomos dvi funkcijos: next ir error (data arrives or doesn't)
            next: this.successFunction,
            error: this.failureFunction
        });
    }

    ngOnInit() {
        this.loadUsers();
    };


    idToBeDeleted: number = 0;

    getID(event:Event){
        const tempId = (event.target as HTMLInputElement).valueAsNumber; //juodoji magija cia 

        console.log(tempId);
        this.idToBeDeleted = tempId;
    }

    deleteButtonClicked(){
        console.log("I tried to delete " + this.idToBeDeleted + " user");
        this.userservice.deleteUserAPI(this.idToBeDeleted).subscribe({
            next: (deletedId: number) => {
                console.log('Deleted user with ID:', deletedId);
                this.loadUsers();
            },
            error: (error: unknown) => {
               console.error('Failed to delete user:', error);
            }
        })
    }

    tobeCreatedname: string = '';
    tobeCreatedAge: number = 0;

    getName(event:Event){
        const tempName = (event.target as HTMLInputElement).value;
        this.tobeCreatedname = tempName;
    }

    getAge(event:Event){
        const tempAge = (event.target as HTMLInputElement).valueAsNumber;
        this.tobeCreatedAge = tempAge;
    }

    addUserButtonClicked(){
        this.userservice.createUserAPI(this.tobeCreatedname, this.tobeCreatedAge).subscribe({
            next: (createdUser) => {
                console.log('user was created: ' + createdUser);
                this.loadUsers();
            },
            error: (error: unknown) => {
                console.error('Failed to delete user:', error);
            }
        });
    }
}
