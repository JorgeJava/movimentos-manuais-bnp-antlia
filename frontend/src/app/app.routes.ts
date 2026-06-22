import { Routes } from '@angular/router';
import { MovimentosManuaisComponent } from './pages/movimentos-manuais/movimentos-manuais.component';

export const routes: Routes = [
  { path: '', component: MovimentosManuaisComponent },
  { path: '**', redirectTo: '' }
];
