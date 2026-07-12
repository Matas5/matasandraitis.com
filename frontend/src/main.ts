import { bootstrapApplication } from '@angular/platform-browser';
import { Component } from '@angular/core';
import { appConfig } from './app/app.config';

import { App } from './app/app';

import { RouterLink, RouterOutlet } from '@angular/router';

bootstrapApplication(App, appConfig);