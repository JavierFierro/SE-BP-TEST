import { Component, EventEmitter, Input, OnInit, Output, inject } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { CuentaService } from '../../../services/cuenta.service';
import { Cuenta, CuentaUpdateRequest } from '../../../models/cuenta.model';

@Component({
  selector: 'app-cuenta-form',
  imports: [ReactiveFormsModule],
  templateUrl: './cuenta-form.component.html',
  styleUrl: './cuenta-form.component.scss'
})
export class CuentaFormComponent implements OnInit {
  private cuentas = inject(CuentaService);

  @Input({ required: true }) cuenta!: Cuenta;
  @Output() cancel = new EventEmitter<void>();
  @Output() saved = new EventEmitter<void>();

  submitting = false;
  errorMsg: string | null = null;

  form = new FormGroup({
    numero_cuenta: new FormControl<string>('', { nonNullable: true, validators: Validators.required }),
    tipo_cuenta: new FormControl<string>('', { nonNullable: true, validators: Validators.required }),
    saldo_inicial: new FormControl<number | null>(null, { validators: Validators.required }),
    estado: new FormControl<string>('', { nonNullable: true, validators: Validators.required })
  });

  ngOnInit(): void {
    this.form.patchValue({
      numero_cuenta: this.cuenta.numero_cuenta,
      tipo_cuenta: this.cuenta.tipo_cuenta,
      saldo_inicial: this.cuenta.saldo_inicial,
      estado: String(this.cuenta.estado)
    });
  }

  onSubmit() {
    if (this.form.invalid || !this.cuenta.id_cuenta || this.submitting) return;
    const v = this.form.getRawValue();
    const payload: CuentaUpdateRequest = {
      numero_cuenta: v.numero_cuenta,
      tipo_cuenta: v.tipo_cuenta,
      saldo_inicial: Number(v.saldo_inicial),
      estado: v.estado === 'true'
    };

    this.submitting = true;
    this.errorMsg = null;
    this.cuentas.update(this.cuenta.id_cuenta, payload).subscribe({
      next: () => {
        this.submitting = false;
        this.saved.emit();
      },
      error: (err) => {
        this.submitting = false;
        this.errorMsg = 'No se pudo actualizar la cuenta. Verifique los datos e intente nuevamente.';
        console.error(err);
      }
    });
  }

  onCancel() {
    if (this.submitting) return;
    this.cancel.emit();
  }
}
