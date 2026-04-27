import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Cuenta, CuentaCreateRequest, CuentaUpdateRequest } from '../models/cuenta.model';

@Injectable({ providedIn: 'root' })
export class CuentaService {
  private http = inject(HttpClient);
  private readonly baseUrl = 'http://localhost:8080/cuentas';

  getByClienteIdentificacion(identificacion: string): Observable<Cuenta[]> {
    return this.http.get<Cuenta[]>(
      `${this.baseUrl}/cliente/identificacion/${encodeURIComponent(identificacion)}`
    );
  }

  create(payload: CuentaCreateRequest): Observable<void> {
    return this.http.post<void>(this.baseUrl, payload);
  }

  update(id: string, payload: CuentaUpdateRequest): Observable<Cuenta> {
    return this.http.put<Cuenta>(`${this.baseUrl}/${id}`, payload);
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
