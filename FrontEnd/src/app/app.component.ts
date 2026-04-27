import { Component } from '@angular/core';
import { RouterOutlet, RouterLink, RouterLinkActive } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  templateUrl: './app.component.html',
  styleUrl: './app.component.scss'
})
export class AppComponent {
  title = 'Banco Pichincha';

  navItems = [
    { label: 'Clientes', path: '/clientes' },
    { label: 'Cuentas', path: '/cuentas' },
    { label: 'Movimientos', path: '/movimientos' },
    { label: 'Reportes', path: '/reportes' }
  ];
}
