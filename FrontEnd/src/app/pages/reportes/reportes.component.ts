import { Component, inject } from '@angular/core';
import { DatePipe, DecimalPipe } from '@angular/common';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { ReporteService } from '../../services/reporte.service';
import { Reporte, ReporteMovimiento } from '../../models/reporte.model';

@Component({
  selector: 'app-reportes',
  imports: [ReactiveFormsModule, DatePipe, DecimalPipe],
  templateUrl: './reportes.component.html',
  styleUrl: './reportes.component.scss'
})
export class ReportesComponent {
  private reportes = inject(ReporteService);

  reporte: Reporte | null = null;
  loading = false;
  downloading = false;
  errorMsg: string | null = null;
  notFoundMsg: string | null = null;

  form = new FormGroup({
    identificacion: new FormControl<string>('', { nonNullable: true, validators: Validators.required }),
    startDate: new FormControl<string>('', { nonNullable: true, validators: Validators.required }),
    endDate: new FormControl<string>('', { nonNullable: true, validators: Validators.required })
  });

  buscar() {
    if (this.form.invalid || this.loading) return;
    const { identificacion, startDate, endDate } = this.form.getRawValue();

    this.loading = true;
    this.errorMsg = null;
    this.notFoundMsg = null;
    this.reporte = null;

    this.reportes.get(identificacion.trim(), startDate, endDate).subscribe({
      next: (data) => {
        if (data) {
          for (const cuenta of data.cuentas) {
            cuenta.movimientos = this.sortByCreatedDateDesc(cuenta.movimientos);
          }
        }
        this.reporte = data ?? null;
        this.loading = false;
      },
      error: (err: HttpErrorResponse) => {
        this.loading = false;
        this.reporte = null;
        if (err.status === 404) {
          this.notFoundMsg = `No se encontró información para la identificación "${identificacion.trim()}".`;
        } else {
          this.errorMsg = err.error?.message ?? 'No se pudo generar el reporte.';
        }
        console.error(err);
      }
    });
  }

  descargar() {
    if (this.form.invalid || this.downloading || this.loading) return;
    const { identificacion, startDate, endDate } = this.form.getRawValue();

    this.downloading = true;
    this.errorMsg = null;
    this.notFoundMsg = null;

    this.reportes.download(identificacion.trim(), startDate, endDate).subscribe({
      next: (response) => {
        this.downloading = false;
        this.triggerPdfDownload(response.archivo, response.nombre);
      },
      error: (err: HttpErrorResponse) => {
        this.downloading = false;
        if (err.status === 404) {
          this.notFoundMsg = `No se encontró información para la identificación "${identificacion.trim()}".`;
        } else {
          this.errorMsg = err.error?.message ?? 'No se pudo descargar el reporte.';
        }
        console.error(err);
      }
    });
  }

  private triggerPdfDownload(base64: string, name: string) {
    const binary = atob(base64);
    const bytes = new Uint8Array(binary.length);
    for (let i = 0; i < binary.length; i++) {
      bytes[i] = binary.charCodeAt(i);
    }
    const blob = new Blob([bytes], { type: 'application/pdf' });
    const url = URL.createObjectURL(blob);
    const filename = name.toLowerCase().endsWith('.pdf') ? name : `${name}.pdf`;
    const link = document.createElement('a');
    link.href = url;
    link.download = filename;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    URL.revokeObjectURL(url);
  }

  private sortByCreatedDateDesc(items: ReporteMovimiento[]): ReporteMovimiento[] {
    return items.slice().sort((a, b) => {
      const da = a.createdDate ? Date.parse(a.createdDate) : 0;
      const db = b.createdDate ? Date.parse(b.createdDate) : 0;
      return db - da;
    });
  }
}
