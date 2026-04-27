import { Cuenta } from './cuenta.model';

export interface Movimiento {
  id_movimiento?: string;
  tipo_movimiento: string;
  valor: number;
  saldo: number;
  isDeleted?: boolean;
  createdDate?: string;
  updatedDate?: string | null;
  cuenta: Cuenta;
}

export interface MovimientoCreateRequest {
  tipo_movimiento: string;
  valor: number;
  id_cuenta: string;
}
