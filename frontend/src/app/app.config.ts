import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core';
import { provideRouter } from '@angular/router';

import { routes } from './app.routes';

export const appConfig: ApplicationConfig = { 
  providers: [ //registers things with Angular's dependency injection system
    provideBrowserGlobalErrorListeners(),
    provideRouter(routes) //mes app.routes.ts turim savo routes
  ]
};
