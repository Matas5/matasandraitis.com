import { inject, Service } from '@angular/core';
import { usersDTO } from '../../models/users.dto';
import { HttpClient } from '@angular/common/http';

// @Service yra tas pats, kaip:  (galima injectint klase i komponentus ir one application wide instance by default)
//  @Injectable({
//   providedIn: 'root'
//  })

@Service()
export class userservice {

    http = inject(HttpClient);

    getUsersAPI() { 
        const url = 'http://localhost:8080/api/users';
        return this.http.get<Array<usersDTO>>(url);
    }
    
    fakeusers: Array<usersDTO> = [
        {
            id: 1,
            username: 'Matux',
            age: 67
        },
        {
            id: 2,
            username: 'Jonas',
            age: 24
        },
        {
            id: 3,
            username: 'Ieva',
            age: 31
        },
        {
            id: 4,
            username: 'Tomas',
            age: 45
        }
    ];

}
