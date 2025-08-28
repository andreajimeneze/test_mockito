package cl.kibernum.tienda.negocio;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cl.kibernum.tienda.models.Producto;
import cl.kibernum.tienda.services.ServicioDescuento;

@ExtendWith(MockitoExtension.class)
public class GestorProductoTest {
    @InjectMocks
    private GestorProducto gestorProducto;

    @Mock
    private ServicioDescuento servicioDescuento;

    @Test
    public void testAplicarDescuentos() {
        Producto notebook = new Producto("Notebook", 150.0);
        Producto lapiz = new Producto("Lápiz pasta", 2);
        List<Producto> listaProductos = new ArrayList<>();
        listaProductos.add(notebook);
        listaProductos.add(lapiz);

        when(servicioDescuento.aplicarDescuento(notebook)).thenReturn(135.0);
        when(servicioDescuento.aplicarDescuento(lapiz)).thenReturn(2.0);

        List<Producto> listaConDescuentos = gestorProducto.aplicarDescuentos(listaProductos);

        verify(servicioDescuento).aplicarDescuento(lapiz);
        verify(servicioDescuento).aplicarDescuento(notebook);

        assertThat(listaConDescuentos)
            .hasSize(2)
            .extracting(Producto::getPrecio);        
    }
}
