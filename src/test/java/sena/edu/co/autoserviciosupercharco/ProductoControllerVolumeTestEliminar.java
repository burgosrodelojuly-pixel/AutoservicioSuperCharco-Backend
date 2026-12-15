package sena.edu.co.autoserviciosupercharco;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import sena.edu.co.autoserviciosupercharco.controller.ProductoController;
import sena.edu.co.autoserviciosupercharco.model.Producto;

import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest(classes = AutoservicioSuperCharcoApplication.class)
public class ProductoControllerVolumeTestEliminar {

    @Autowired
    private ProductoController productoController;

    @Test
    public void testEliminarProductoVolumen() {

        int numeroRegistros = 1000;

        for (int i = 1; i <= numeroRegistros; i++) {

            Producto producto = new Producto();
            producto.setNombre("Producto para eliminar " + i);
            producto.setCategoria("Pruebas");
            producto.setPrecio(1500.0);
            producto.setStock(10);

            Producto guardado = productoController.guardarProducto(producto);

            productoController.eliminarProducto(guardado.getIdproducto());

        }

        assertFalse(productoController.listarProductos().stream()
                .anyMatch(p -> p.getNombre().startsWith("Producto para eliminar ")));
    }
}