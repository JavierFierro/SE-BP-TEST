import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Movimiento, MovimientoCreateRequest } from '../models/movimiento.model';

@Injectable({ providedIn: 'root' })
export class MovimientoService {
  private http = inject(HttpClient);
  private readonly baseUrl = 'http://localhost:8080/movimientos';

  getByCuentaNumero(numeroCuenta: string): Observable<Movimiento[]> {
    return this.http.get<Movimiento[]>(
      `${this.baseUrl}/cuenta/numero/${encodeURIComponent(numeroCuenta)}`
    );
  }

  create(payload: MovimientoCreateRequest): Observable<void> {
    return this.http.post<void>(this.baseUrl, payload);
  }
}
