import { Component, EventEmitter, Output, inject } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { FormControl, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { MovimientoService } from '../../../services/movimiento.service';
import { CuentaService } from '../../../services/cuenta.service';
import { MovimientoCreateRequest } from '../../../models/movimiento.model';
import { Cuenta } from '../../../models/cuenta.model';

type Step = 'identificacion' | 'select' | 'form';

@Component({
  selector: 'app-movimiento-create',
  imports: [FormsModule, ReactiveFormsModule, DecimalPipe],
  templateUrl: './movimiento-create.component.html',
  styleUrl: './movimiento-create.component.scss'
})
export class MovimientoCreateComponent {
  private movimientosSvc = inject(MovimientoService);
  private cuentasSvc = inject(CuentaService);

  @Output() cancel = new EventEmitter<void>();
  @Output() saved = new EventEmitter<Cuenta>();

  step: Step = 'identificacion';

  identificacion = '';
  loadingCuentas = false;
  cuentasError: string | null = null;
  cuentasNotFound: string | null = null;
  cuentas: Cuenta[] = [];

  selectedCuenta: Cuenta | null = null;

  submitting = false;
  errorMsg: string | null = null;

  form = new FormGroup({
    tipo_movimiento: new FormControl<string>('', { nonNullable: true, validators: Validators.required }),
    valor: new FormControl<number | null>(null, { validators: Validators.required })
  });

  fetchCuentas() {
    const id = this.identificacion.trim();
    if (!id || this.loadingCuentas) return;

    this.loadingCuentas = true;
    this.cuentasError = null;
    this.cuentasNotFound = null;

    this.cuentasSvc.getByClienteIdentificacion(id).subscribe({
      next: (data) => {
        this.cuentas = data ?? [];
        this.loadingCuentas = false;
        if (this.cuentas.length === 0) {
          this.cuentasNotFound = `No se encontraron cuentas para la identificación "${id}".`;
        } else {
          this.step = 'select';
        }
      },
      error: (err: HttpErrorResponse) => {
        this.loadingCuentas = false;
        this.cuentas = [];
        if (err.status === 404) {
          this.cuentasNotFound = `No se encontraron cuentas para la identificación "${id}".`;
        } else {
          this.cuentasError = err.error?.message ?? 'No se pudieron cargar las cuentas.';
        }
        console.error(err);
      }
    });
  }

  selectCuenta(c: Cuenta) {
    if (!c.id_cuenta) return;
    this.selectedCuenta = c;
    this.step = 'form';
    this.errorMsg = null;
  }

  backToIdentificacion() {
    if (this.submitting) return;
    this.step = 'identificacion';
    this.cuentas = [];
    this.selectedCuenta = null;
    this.cuentasNotFound = null;
    this.cuentasError = null;
  }

  backToSelect() {
    if (this.submitting) return;
    this.step = 'select';
    this.selectedCuenta = null;
    this.form.reset({
      tipo_movimiento: '',
      valor: null
    });
    this.errorMsg = null;
  }

  onSubmit() {
    if (this.form.invalid || !this.selectedCuenta?.id_cuenta || this.submitting) return;
    const v = this.form.getRawValue();
    const cuenta = this.selectedCuenta;
    const payload: MovimientoCreateRequest = {
      tipo_movimiento: v.tipo_movimiento,
      valor: Number(v.valor),
      id_cuenta: cuenta.id_cuenta!
    };

    this.submitting = true;
    this.errorMsg = null;
    this.movimientosSvc.create(payload).subscribe({
      next: () => {
        this.submitting = false;
        this.saved.emit(cuenta);
      },
      error: (err: HttpErrorResponse) => {
        this.submitting = false;
        this.errorMsg = err.error?.message ?? 'No se pudo crear el movimiento.';
        console.error(err);
      }
    });
  }

  onCancel() {
    if (this.submitting || this.loadingCuentas) return;
    this.cancel.emit();
  }
}
