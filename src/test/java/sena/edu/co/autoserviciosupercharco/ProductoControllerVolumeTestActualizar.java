package sena.edu.co.autoserviciosupercharco;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import sena.edu.co.autoserviciosupercharco.controller.ProductoController;
import sena.edu.co.autoserviciosupercharco.model.Producto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(classes = AutoservicioSuperCharcoApplication.class)
public class ProductoControllerVolumeTestActualizar {

    @Autowired
    private ProductoController productoController;

    @Test
    public void testActualizarProductoVolumen() {

        int numeroRegistros = 1000;

        for (int i = 1; i <= numeroRegistros; i++) {

            Producto producto = new Producto();
            producto.setNombre("Producto actualizado " + i);
            producto.setCategoria("Pruebas");
            producto.setPrecio(2000.0);
            producto.setStock(20);

            Producto guardado = productoController.guardarProducto(producto);

            Producto actualizado = productoController.actualizarProducto(
                    guardado.getIdproducto(), producto);

            assertNotNull(actualizado);
            assertEquals("Producto actualizado " + i,
                    actualizado.getNombre());
        }
    }
}