import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Cliente, ClienteCreateRequest } from '../models/cliente.model';

@Injectable({ providedIn: 'root' })
export class ClienteService {
  private http = inject(HttpClient);
  private readonly baseUrl = 'http://localhost:8080/clientes';

  getAll(): Observable<Cliente[]> {
    return this.http.get<Cliente[]>(this.baseUrl);
  }

  getByIdentificacion(identificacion: string): Observable<Cliente> {
    return this.http.get<Cliente>(`${this.baseUrl}/identificacion/${encodeURIComponent(identificacion)}`);
  }

  create(payload: ClienteCreateRequest): Observable<Cliente> {
    return this.http.post<Cliente>(this.baseUrl, payload);
  }

  update(id: string, payload: ClienteCreateRequest): Observable<Cliente> {
    return this.http.put<Cliente>(`${this.baseUrl}/${id}`, payload);
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
