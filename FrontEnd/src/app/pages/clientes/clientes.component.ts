import { Component, inject } from '@angular/core';
import { DatePipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { ClienteService } from '../../services/cliente.service';
import { Cliente } from '../../models/cliente.model';
import { ClienteFormComponent } from './cliente-form/cliente-form.component';

@Component({
  selector: 'app-clientes',
  imports: [ClienteFormComponent, DatePipe, FormsModule],
  templateUrl: './clientes.component.html',
  styleUrl: './clientes.component.scss'
})
export class ClientesComponent {
  private clientes = inject(ClienteService);

  list: Cliente[] = [];
  loading = false;
  errorMsg: string | null = null;
  notFoundMsg: string | null = null;
  hasSearched = false;

  searchId = '';

  showForm = false;
  editing: Cliente | null = null;

  confirmingDelete: Cliente | null = null;
  deleting = false;
  deleteErrorMsg: string | null = null;

  buscarTodos() {
    this.loading = true;
    this.errorMsg = null;
    this.notFoundMsg = null;
    this.clientes.getAll().subscribe({
      next: (data) => {
        this.list = data ?? [];
        this.loading = false;
        this.hasSearched = true;
      },
      error: (err) => {
        this.loading = false;
        this.hasSearched = true;
        this.errorMsg = 'No se pudo cargar la lista de clientes.';
        console.error(err);
      }
    });
  }

  buscarPorId() {
    const id = this.searchId.trim();
    if (!id || this.loading) return;

    this.loading = true;
    this.errorMsg = null;
    this.notFoundMsg = null;
    this.clientes.getByIdentificacion(id).subscribe({
      next: (cliente) => {
        this.list = cliente ? [cliente] : [];
        this.loading = false;
        this.hasSearched = true;
      },
      error: (err: HttpErrorResponse) => {
        this.loading = false;
        this.hasSearched = true;
        this.list = [];
        if (err.status === 404) {
          this.notFoundMsg = `No se encontró un cliente con identificación "${id}".`;
        } else {
          this.errorMsg = 'No se pudo realizar la búsqueda.';
        }
        console.error(err);
      }
    });
  }

  openCreate() {
    this.editing = null;
    this.showForm = true;
  }

  openEdit(cliente: Cliente) {
    this.editing = cliente;
    this.showForm = true;
  }

  closeForm() {
    this.showForm = false;
    this.editing = null;
  }

  onSaved() {
    this.showForm = false;
    this.editing = null;
    this.buscarTodos();
  }

  askDelete(cliente: Cliente) {
    this.confirmingDelete = cliente;
    this.deleteErrorMsg = null;
  }

  cancelDelete() {
    if (this.deleting) return;
    this.confirmingDelete = null;
    this.deleteErrorMsg = null;
  }

  confirmDelete() {
    if (!this.confirmingDelete?.id_cliente || this.deleting) return;
    this.deleting = true;
    this.deleteErrorMsg = null;
    this.clientes.delete(this.confirmingDelete.id_cliente).subscribe({
      next: () => {
        this.deleting = false;
        this.confirmingDelete = null;
        this.buscarTodos();
      },
      error: (err) => {
        this.deleting = false;
        this.deleteErrorMsg = 'No se pudo eliminar el cliente.';
        console.error(err);
      }
    });
  }
}
