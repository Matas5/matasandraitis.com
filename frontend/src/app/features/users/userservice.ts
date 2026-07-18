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

    deleteUserAPI(id: number){
        const url = `http://localhost:8080/api/users/${id}`;
        console.log("deleteUserAPI was called:" + url);
        return this.http.delete<number>(url);
    }

    createUserAPI(username: string, age: number){
        const body = {
            "username": username,
            "age": age
        };
        const url = 'http://localhost:8080/api/users';
        console.log("createUserAPI was called" + JSON.stringify(body));
        return this.http.post(url, body);
    }   
}
