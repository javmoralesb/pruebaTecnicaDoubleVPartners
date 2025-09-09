import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { GithubService } from '../../services/github.service';
import { NgChartsModule } from 'ng2-charts';
import { ChartData, ChartOptions } from 'chart.js';
import 'chart.js/auto';

@Component({
  selector: 'app-user-detail',
  standalone: true,
  imports: [CommonModule, NgChartsModule, RouterLink],
  templateUrl: './user-detail.component.html',
  styleUrls: ['./user-detail.component.css']
})
export class UserDetailComponent {
  login = '';
  user: any = null;
  errorMessage = '';
  q: string | null = null;

  chartData: ChartData<'bar'> = {
    labels: ['Perfil'],
    datasets: [
      { label: 'Seguidores', data: [0] },
      { label: 'Seguidos',   data: [0] }
    ]
  };

  chartOptions: ChartOptions<'bar'> = {
    responsive: true,
    scales: { y: { beginAtZero: true } },
    plugins: {
      legend: { display: true, position: 'top' },
      title:  { display: true, text: 'Seguidores vs Seguidos' }
    }
  };

  constructor(private route: ActivatedRoute, private gh: GithubService) {
    this.route.queryParamMap.subscribe(qp => { this.q = qp.get('q'); });

    this.route.paramMap.subscribe(async pm => {
      this.login = pm.get('login')!;
      this.errorMessage = '';
      this.user = null;

      try {
        this.user = await this.gh.getUserByLoginPromise(this.login);
        const followers = Number(this.user?.followers ?? 0);
        const following = Number(this.user?.following ?? 0);
        this.chartData = {
          labels: ['Perfil'],
          datasets: [
            { label: 'Seguidores', data: [followers] },
            { label: 'Seguidos',   data: [following] }
          ]
        };
      } catch {
        this.errorMessage = `No fue posible cargar el detalle de "${this.login}".`;
      }
    });
  }
}