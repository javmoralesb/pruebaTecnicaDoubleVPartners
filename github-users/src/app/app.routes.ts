import { Routes } from '@angular/router';
import { SearchUsersComponent } from './components/search-users/search-users.component';
import { UserDetailComponent } from './components/user-detail/user-detail.component';
import { userGuard } from './guards/user.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'search', pathMatch: 'full' },
  { path: 'search', component: SearchUsersComponent },
  { path: 'user/:login', component: UserDetailComponent, canActivate: [userGuard] },
  { path: '**', redirectTo: 'search' }
];