import { Component, EventEmitter, Input, OnInit, Output, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ClienteService } from '../../../services/cliente.service';
import { Cliente, ClienteCreateRequest } from '../../../models/cliente.model';

@Component({
  selector: 'app-cliente-form',
  imports: [ReactiveFormsModule],
  templateUrl: './cliente-form.component.html',
  styleUrl: './cliente-form.component.scss'
})
export class ClienteFormComponent implements OnInit {
  private fb = inject(FormBuilder);
  private clientes = inject(ClienteService);

  @Input() cliente: Cliente | null = null;
  @Output() cancel = new EventEmitter<void>();
  @Output() saved = new EventEmitter<void>();

  submitting = false;
  errorMsg: string | null = null;

  form = this.fb.group({
    identificacion: ['', Validators.required],
    nombre: ['', Validators.required],
    genero: ['', Validators.required],
    edad: ['', Validators.required],
    direccion: ['', Validators.required],
    telefono: ['', Validators.required],
    contrasena: ['', Validators.required],
    estado: ['', Validators.required]
  });

  get isEdit(): boolean {
    return this.cliente !== null;
  }

  ngOnInit(): void {
    if (this.cliente) {
      const c = this.cliente;
      this.form.patchValue({
        identificacion: c.persona.identificacion,
        nombre: c.persona.nombre,
        genero: c.persona.genero,
        edad: c.persona.edad,
        direccion: c.persona.direccion,
        telefono: c.persona.telefono,
        contrasena: c.contrasena,
        estado: String(c.estado)
      });
    }
  }

  onSubmit() {
    if (this.form.invalid || this.submitting) return;
    const v = this.form.getRawValue();
    const payload: ClienteCreateRequest = {
      identificacion: v.identificacion!,
      nombre: v.nombre!,
      genero: v.genero!,
      edad: String(v.edad),
      direccion: v.direccion!,
      telefono: v.telefono!,
      contrasena: v.contrasena!,
      estado: v.estado === 'true'
    };

    this.submitting = true;
    this.errorMsg = null;

    const request$ = this.isEdit && this.cliente?.id_cliente
      ? this.clientes.update(this.cliente.id_cliente, payload)
      : this.clientes.create(payload);

    request$.subscribe({
      next: () => {
        this.submitting = false;
        this.saved.emit();
      },
      error: (err) => {
        this.submitting = false;
        this.errorMsg = this.isEdit
          ? 'No se pudo actualizar el cliente. Verifique los datos e intente nuevamente.'
          : 'No se pudo guardar el cliente. Verifique los datos e intente nuevamente.';
        console.error(err);
      }
    });
  }

  onCancel() {
    if (this.submitting) return;
    this.cancel.emit();
  }
}
