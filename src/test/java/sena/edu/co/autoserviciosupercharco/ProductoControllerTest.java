package sena.edu.co.autoserviciosupercharco;


import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import sena.edu.co.autoserviciosupercharco.controller.ProductoController;
import sena.edu.co.autoserviciosupercharco.model.Producto;
import sena.edu.co.autoserviciosupercharco.service.ProductoService;

@ExtendWith(MockitoExtension.class)
class ProductoControllerTest {

    @Mock
    private ProductoService productoService;

    @InjectMocks
    private ProductoController productoController;

    @Test
    void listarProductos() {
        when(productoService.listarProductos())
                .thenReturn(List.of());

        List<Producto> resultado =
                productoController.listarProductos();

        assertNotNull(resultado);
        assertEquals(0, resultado.size());
        verify(productoService).listarProductos();
    }

    @Test
    void guardarProducto() {
        Producto producto = new Producto();

        when(productoService.guardarProducto(producto))
                .thenReturn(producto);

        Producto resultado =
                productoController.guardarProducto(producto);

        assertNotNull(resultado);
        verify(productoService).guardarProducto(producto);
    }

    @Test
    void actualizarProducto() {
        Long id = 1L;
        Producto producto = new Producto();

        when(productoService.actualizarProducto(id, producto))
                .thenReturn(producto);

        Producto resultado =
                productoController.actualizarProducto(id, producto);

        assertNotNull(resultado);
        verify(productoService).actualizarProducto(id, producto);
    }

    @Test
    void eliminarProducto() {
        Long id = 1L;

        doNothing().when(productoService).eliminarProducto(id);

        String resultado = productoController.eliminarProducto(id);

        assertEquals("Producto eliminado correctamente", resultado);
        verify(productoService).eliminarProducto(id);
    }
}