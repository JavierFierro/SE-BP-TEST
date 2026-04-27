import { Component, inject } from '@angular/core';
import { DatePipe, DecimalPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { MovimientoService } from '../../services/movimiento.service';
import { Movimiento } from '../../models/movimiento.model';
import { Cuenta } from '../../models/cuenta.model';
import { MovimientoCreateComponent } from './movimiento-create/movimiento-create.component';

@Component({
  selector: 'app-movimientos',
  imports: [DatePipe, DecimalPipe, FormsModule, MovimientoCreateComponent],
  templateUrl: './movimientos.component.html',
  styleUrl: './movimientos.component.scss'
})
export class MovimientosComponent {
  private movimientos = inject(MovimientoService);

  list: Movimiento[] = [];
  loading = false;
  errorMsg: string | null = null;
  notFoundMsg: string | null = null;
  hasSearched = false;

  searchNumero = '';
  lastSearchedNumero: string | null = null;

  showCreate = false;

  buscar() {
    const numero = this.searchNumero.trim();
    if (!numero || this.loading) return;

    this.loading = true;
    this.errorMsg = null;
    this.notFoundMsg = null;
    this.movimientos.getByCuentaNumero(numero).subscribe({
      next: (data) => {
        this.list = this.sortByCreatedDateDesc(data ?? []);
        this.loading = false;
        this.hasSearched = true;
        this.lastSearchedNumero = numero;
        if (this.list.length === 0) {
          this.notFoundMsg = `No se encontraron movimientos para la cuenta "${numero}".`;
        }
      },
      error: (err: HttpErrorResponse) => {
        this.loading = false;
        this.hasSearched = true;
        this.list = [];
        this.lastSearchedNumero = numero;
        if (err.status === 404) {
          this.notFoundMsg = `No se encontraron movimientos para la cuenta "${numero}".`;
        } else {
          this.errorMsg = 'No se pudo realizar la búsqueda.';
        }
        console.error(err);
      }
    });
  }

  openCreate() {
    this.showCreate = true;
  }

  closeCreate() {
    this.showCreate = false;
  }

  onCreated(cuenta: Cuenta) {
    this.showCreate = false;
    this.searchNumero = cuenta.numero_cuenta;
    this.buscar();
  }

  private sortByCreatedDateDesc(items: Movimiento[]): Movimiento[] {
    return items.slice().sort((a, b) => {
      const da = a.createdDate ? Date.parse(a.createdDate) : 0;
      const db = b.createdDate ? Date.parse(b.createdDate) : 0;
      return db - da;
    });
  }
}
