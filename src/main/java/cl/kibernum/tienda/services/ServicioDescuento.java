package cl.kibernum.tienda.services;

import cl.kibernum.tienda.models.Producto;

public interface ServicioDescuento {
    double aplicarDescuento(Producto producto);
}
