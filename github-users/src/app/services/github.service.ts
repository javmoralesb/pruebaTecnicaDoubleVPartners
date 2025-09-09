import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { firstValueFrom } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class GithubService {
  private readonly api = 'https://api.github.com';

  constructor(private http: HttpClient) {}

  searchUsers$(term: string): Observable<{ items: any[] }> {
    const q = encodeURIComponent(term.trim());
    return this.http.get<{ items: any[] }>(`${this.api}/search/users?q=${q}&per_page=10`);
  }

  searchUsersPromise(term: string): Promise<any[]> {
    return firstValueFrom(
      this.searchUsers$(term).pipe(
        map(r => r?.items ?? [])
      )
    );
  }

  getUserByLogin$(login: string): Observable<any> {
    return this.http.get<any>(`${this.api}/users/${login}`);
  }

  getUserByLoginPromise(login: string): Promise<any> {
    return firstValueFrom(this.getUserByLogin$(login));
  }

  getScoreForLogin$(login: string): Observable<number | null> {
    return this.searchUsers$(login).pipe(
      map(r =>
        (r.items || []).find(u => (u.login || '').toLowerCase() === login.toLowerCase())
          ?.score ?? null
      )
    );
  }
}