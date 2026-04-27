import { Component, EventEmitter, OnInit, Output, inject } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ClienteService } from '../../../services/cliente.service';
import { CuentaService } from '../../../services/cuenta.service';
import { Cliente } from '../../../models/cliente.model';
import { CuentaCreateRequest } from '../../../models/cuenta.model';

type Step = 'select' | 'form';

@Component({
  selector: 'app-cuenta-create',
  imports: [ReactiveFormsModule],
  templateUrl: './cuenta-create.component.html',
  styleUrl: './cuenta-create.component.scss'
})
export class CuentaCreateComponent implements OnInit {
  private clientesSvc = inject(ClienteService);
  private cuentasSvc = inject(CuentaService);

  @Output() cancel = new EventEmitter<void>();
  @Output() saved = new EventEmitter<void>();

  step: Step = 'select';

  clientes: Cliente[] = [];
  loadingClientes = false;
  loadError: string | null = null;

  selected: Cliente | null = null;

  submitting = false;
  errorMsg: string | null = null;

  form = new FormGroup({
    numero_cuenta: new FormControl<string>('', { nonNullable: true, validators: Validators.required }),
    tipo_cuenta: new FormControl<string>('', { nonNullable: true, validators: Validators.required }),
    saldo_inicial: new FormControl<number | null>(null, { validators: Validators.required }),
    estado: new FormControl<string>('', { nonNullable: true, validators: Validators.required })
  });

  ngOnInit(): void {
    this.loadClientes();
  }

  loadClientes() {
    this.loadingClientes = true;
    this.loadError = null;
    this.clientesSvc.getAll().subscribe({
      next: (data) => {
        this.clientes = data ?? [];
        this.loadingClientes = false;
      },
      error: (err) => {
        this.loadingClientes = false;
        this.loadError = 'No se pudo cargar la lista de clientes.';
        console.error(err);
      }
    });
  }

  selectCliente(c: Cliente) {
    if (!c.id_cliente) return;
    this.selected = c;
    this.step = 'form';
    this.errorMsg = null;
  }

  back() {
    if (this.submitting) return;
    this.step = 'select';
    this.selected = null;
    this.form.reset({
      numero_cuenta: '',
      tipo_cuenta: '',
      saldo_inicial: null,
      estado: ''
    });
    this.errorMsg = null;
  }

  onCancel() {
    if (this.submitting) return;
    this.cancel.emit();
  }

  onSubmit() {
    if (this.form.invalid || !this.selected?.id_cliente || this.submitting) return;
    const v = this.form.getRawValue();
    const payload: CuentaCreateRequest = {
      numero_cuenta: v.numero_cuenta,
      tipo_cuenta: v.tipo_cuenta,
      saldo_inicial: Number(v.saldo_inicial),
      estado: v.estado === 'true',
      id_cliente: this.selected.id_cliente
    };

    this.submitting = true;
    this.errorMsg = null;
    this.cuentasSvc.create(payload).subscribe({
      next: () => {
        this.submitting = false;
        this.saved.emit();
      },
      error: (err) => {
        this.submitting = false;
        this.errorMsg = 'No se pudo crear la cuenta.';
        console.error(err);
      }
    });
  }
}
