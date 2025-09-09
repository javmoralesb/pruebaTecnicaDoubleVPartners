import { inject } from '@angular/core';
import { CanActivateFn, Router, ActivatedRouteSnapshot } from '@angular/router';
import { GithubService } from '../services/github.service';
import { firstValueFrom } from 'rxjs';

export const userGuard: CanActivateFn = async (route: ActivatedRouteSnapshot) => {
  const router = inject(Router);
  const gh = inject(GithubService);

  const login = route.paramMap.get('login')!;
  const qpScore = route.queryParamMap.get('score');
  let score = qpScore ? Number(qpScore) : null;

  if (score == null || Number.isNaN(score)) {
    score = await firstValueFrom(gh.getScoreForLogin$(login));
  }

  if (score != null && score >= 30) return true;

  router.navigate(['/search'], { queryParams: { error: 'low-score', user: login } });
  return false;
};