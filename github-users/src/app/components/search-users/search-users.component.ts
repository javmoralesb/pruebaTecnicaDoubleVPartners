import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink, ActivatedRoute } from '@angular/router';
import { GithubService } from '../../services/github.service';
import { NgChartsModule } from 'ng2-charts';   
import { ChartData, ChartOptions } from 'chart.js';       
import { forkJoin } from 'rxjs';                          
import { ErrorBannerComponent } from '../../shared/error-banner/error-banner.component';

@Component({
  selector: 'app-search-users',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink, NgChartsModule, ErrorBannerComponent],
  templateUrl: './search-users.component.html',
  styleUrls: ['./search-users.component.css']
})
export class SearchUsersComponent {
  term = '';
  searched = false;
  loading = false;
  errorMessage = '';
  users: Array<{ login: string; id: number; score: number }> = [];
  private readonly minChars = 4;

  barData: ChartData<'bar'> = { labels: [], datasets: [{ label: 'Seguidores', data: [] }] };
  barOptions: ChartOptions<'bar'> = { responsive: true, scales: { y: { beginAtZero: true } } };

  constructor(private gh: GithubService, private route: ActivatedRoute) {
    this.route.queryParamMap.subscribe(qp => {
      const err = qp.get('error');
      const user = qp.get('user');
      if (err === 'low-score' && user) {
        this.errorMessage = `El usuario "${user}" tiene score < 30 y no puede ver el detalle.`;
      }
      const q = qp.get('q');
      if (q && q !== this.term) {
        this.term = q;
        this.search();
      }
    });
  }

  search() {
    const value = (this.term || '').trim();
    this.searched = true;
    this.errorMessage = '';
    this.users = [];
    this.barData = { labels: [], datasets: [{ label: 'Seguidores', data: [] }] };

    if (value.length < this.minChars && !value.toLowerCase().includes('doublevpartners')) {
      this.errorMessage = `Ingresa al menos ${this.minChars} caracteres para buscar.`;
      return;
    }

    this.loading = true;
    this.gh.searchUsers$(value).subscribe({
      next: (res) => {
        this.users = (res.items || []).slice(0, 10)
          .map(u => ({ login: u.login, id: u.id, score: u.score }));

        if (this.users.length === 0) {
          this.errorMessage = `No se encontraron usuarios para "${value}".`;
          this.loading = false;
          return;
        }
        this.loadFollowersChart(this.users.map(u => u.login));
      },
      error: () => {
        this.errorMessage = 'Error consultando GitHub. Intenta nuevamente.';
        this.loading = false;
      }
    });
  }

  private loadFollowersChart(logins: string[]) {
    forkJoin(logins.map(l => this.gh.getUserByLogin$(l))).subscribe({
      next: (details: any[]) => {
        this.barData = {
          labels: details.map(d => d.login),
          datasets: [{ label: 'Seguidores', data: details.map(d => d.followers ?? 0) }]
        };
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'No fue posible armar el gráfico de seguidores.';
        this.loading = false;
      }
    });
  }
}