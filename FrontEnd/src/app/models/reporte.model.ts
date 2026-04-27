export interface ReporteCliente {
  nombre: string;
  identificacion: string;
  genero: string;
  edad: string;
  direccion: string;
  telefono: string;
  estado: boolean;
}

export interface ReporteMovimiento {
  id_movimiento: string | null;
  tipo_movimiento: string;
  valor: number;
  saldo: number;
  createdDate: string;
}

export interface ReporteCuenta {
  numero_cuenta: string;
  tipo_cuenta: string;
  saldo_inicial: number;
  estado: boolean;
  createdDate: string;
  updatedDate: string | null;
  movimientos: ReporteMovimiento[];
}

export interface Reporte {
  cliente: ReporteCliente;
  cuentas: ReporteCuenta[];
}

export interface ReporteDownloadResponse {
  nombre: string;
  archivo: string;
}
