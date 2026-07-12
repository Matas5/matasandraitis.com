import { Routes } from '@angular/router';
import { Homepage } from './features/homepage/homepage';
import { List } from './features/list/list';

export const routes: Routes = [
    {
        path: '', 
        component: Homepage
    },
    {
        path: 'list',
        component: List
    }
];
