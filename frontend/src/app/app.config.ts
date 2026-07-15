import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core';
import { provideRouter } from '@angular/router';

import { routes } from './app.routes';
import { provideHttpClient } from '@angular/common/http';

export const appConfig: ApplicationConfig = { 
  providers: [ //registers things with Angular's dependency injection system
    provideBrowserGlobalErrorListeners(),
    provideRouter(routes), //mes app.routes.ts turim savo routes
    provideHttpClient()
  ]
};
