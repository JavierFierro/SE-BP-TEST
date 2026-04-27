import { Cliente } from './cliente.model';

export interface Cuenta {
  id_cuenta?: string;
  numero_cuenta: string;
  tipo_cuenta: string;
  saldo_inicial: number;
  estado: boolean;
  isDeleted?: boolean;
  createdDate?: string;
  updatedDate?: string | null;
  cliente: Cliente;
}

export interface CuentaUpdateRequest {
  numero_cuenta: string;
  tipo_cuenta: string;
  saldo_inicial: number;
  estado: boolean;
}

export interface CuentaCreateRequest extends CuentaUpdateRequest {
  id_cliente: string;
}
