package cl.kibernum.tienda.negocio;

import java.util.List;
import java.util.stream.Collectors;

import cl.kibernum.tienda.models.Producto;
import cl.kibernum.tienda.services.ServicioDescuento;

public class GestorProducto {
    private ServicioDescuento servicioDescuento;

    public GestorProducto(ServicioDescuento servicioDescuento) {
        this.servicioDescuento = servicioDescuento;
    }

    public List<Producto> aplicarDescuentos(List<Producto> listaProductos) {
        return listaProductos.stream()
            .map(p -> new Producto(p.getNombre(), servicioDescuento.aplicarDescuento(p)))
            .collect(Collectors.toList());
    }
    
}
