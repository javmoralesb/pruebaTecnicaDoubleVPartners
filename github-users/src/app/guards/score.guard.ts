import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class ScoreGuard implements CanActivate {
  constructor(private router: Router) {}

  canActivate(route: ActivatedRouteSnapshot): boolean {
    const score = Number(route.queryParams['score']);
    if (score && score >= 30.0) {
      return true;
    } else {
      this.router.navigate(['/']);
      return false;
    }
  }
}
