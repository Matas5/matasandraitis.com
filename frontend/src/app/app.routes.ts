import { Routes } from '@angular/router';
import { Homepage } from './features/homepage/homepage';
import { Users } from './features/users/users';

export const routes: Routes = [
    {
        path: '', 
        component: Homepage
    },
    {
        path: 'users',
        component: Users
    }
];
