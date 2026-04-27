import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Reporte, ReporteDownloadResponse } from '../models/reporte.model';

@Injectable({ providedIn: 'root' })
export class ReporteService {
  private http = inject(HttpClient);
  private readonly baseUrl = 'http://localhost:8080/reportes';

  get(identificacion: string, startDate: string, endDate: string): Observable<Reporte> {
    const params = new HttpParams()
      .set('startDate', startDate)
      .set('endDate', endDate);
    return this.http.get<Reporte>(
      `${this.baseUrl}/${encodeURIComponent(identificacion)}/data`,
      { params }
    );
  }

  download(identificacion: string, startDate: string, endDate: string): Observable<ReporteDownloadResponse> {
    const params = new HttpParams()
      .set('startDate', startDate)
      .set('endDate', endDate);
    return this.http.get<ReporteDownloadResponse>(
      `${this.baseUrl}/${encodeURIComponent(identificacion)}`,
      { params }
    );
  }
}
