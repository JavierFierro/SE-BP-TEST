export interface Persona {
  identificacion: string;
  nombre: string;
  genero: string;
  edad: string;
  direccion: string;
  telefono: string;
  createdDate?: string;
  updatedDate?: string;
}

export interface Cliente {
  id_cliente?: string;
  contrasena: string;
  estado: boolean;
  isDeleted?: boolean;
  persona: Persona;
}

export interface ClienteCreateRequest {
  identificacion: string;
  nombre: string;
  genero: string;
  edad: string;
  direccion: string;
  telefono: string;
  contrasena: string;
  estado: boolean;
}
