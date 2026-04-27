import { Component, inject } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { CuentaService } from '../../services/cuenta.service';
import { Cuenta } from '../../models/cuenta.model';
import { CuentaFormComponent } from './cuenta-form/cuenta-form.component';
import { CuentaCreateComponent } from './cuenta-create/cuenta-create.component';

@Component({
  selector: 'app-cuentas',
  imports: [CuentaFormComponent, CuentaCreateComponent, DecimalPipe, FormsModule],
  templateUrl: './cuentas.component.html',
  styleUrl: './cuentas.component.scss'
})
export class CuentasComponent {
  private cuentas = inject(CuentaService);

  list: Cuenta[] = [];
  loading = false;
  errorMsg: string | null = null;
  notFoundMsg: string | null = null;
  hasSearched = false;

  searchId = '';
  lastSearchedId: string | null = null;

  showForm = false;
  editing: Cuenta | null = null;

  showCreate = false;

  confirmingDelete: Cuenta | null = null;
  deleting = false;
  deleteErrorMsg: string | null = null;

  buscar() {
    const id = this.searchId.trim();
    if (!id || this.loading) return;

    this.loading = true;
    this.errorMsg = null;
    this.notFoundMsg = null;
    this.cuentas.getByClienteIdentificacion(id).subscribe({
      next: (data) => {
        this.list = data ?? [];
        this.loading = false;
        this.hasSearched = true;
        this.lastSearchedId = id;
        if (this.list.length === 0) {
          this.notFoundMsg = `No se encontraron cuentas para la identificación "${id}".`;
        }
      },
      error: (err: HttpErrorResponse) => {
        this.loading = false;
        this.hasSearched = true;
        this.list = [];
        this.lastSearchedId = id;
        if (err.status === 404) {
          this.notFoundMsg = `No se encontraron cuentas para la identificación "${id}".`;
        } else {
          this.errorMsg = 'No se pudo realizar la búsqueda.';
        }
        console.error(err);
      }
    });
  }

  private refresh() {
    if (this.lastSearchedId) {
      this.searchId = this.lastSearchedId;
      this.buscar();
    }
  }

  openEdit(cuenta: Cuenta) {
    this.editing = cuenta;
    this.showForm = true;
  }

  openCreate() {
    this.showCreate = true;
  }

  closeCreate() {
    this.showCreate = false;
  }

  onCreated() {
    this.showCreate = false;
    this.refresh();
  }

  closeForm() {
    this.showForm = false;
    this.editing = null;
  }

  onSaved() {
    this.showForm = false;
    this.editing = null;
    this.refresh();
  }

  askDelete(cuenta: Cuenta) {
    this.confirmingDelete = cuenta;
    this.deleteErrorMsg = null;
  }

  cancelDelete() {
    if (this.deleting) return;
    this.confirmingDelete = null;
    this.deleteErrorMsg = null;
  }

  confirmDelete() {
    if (!this.confirmingDelete?.id_cuenta || this.deleting) return;
    this.deleting = true;
    this.deleteErrorMsg = null;
    this.cuentas.delete(this.confirmingDelete.id_cuenta).subscribe({
      next: () => {
        this.deleting = false;
        this.confirmingDelete = null;
        this.refresh();
      },
      error: (err) => {
        this.deleting = false;
        this.deleteErrorMsg = 'No se pudo eliminar la cuenta.';
        console.error(err);
      }
    });
  }
}
