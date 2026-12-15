package sena.edu.co.autoserviciosupercharco;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import sena.edu.co.autoserviciosupercharco.controller.ProductoController;
import sena.edu.co.autoserviciosupercharco.model.Producto;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = AutoservicioSuperCharcoApplication.class)
public class ProductoControllerVolumeTestListarTodos {

    @Autowired
    private ProductoController productoController;

    @Test
    public void testListarTodosProductosVolumen() {

        int numeroRegistros = 1000;

        List<Producto> productos = new ArrayList<>();

        for (int i = 1; i <= numeroRegistros; i++) {

            Producto producto = new Producto();
            producto.setNombre("Producto para listar " + i);
            producto.setCategoria("Pruebas");
            producto.setPrecio(2500.0);
            producto.setStock(20);

            productoController.guardarProducto(producto);
        }

        productos = productoController.listarProductos();

        assertEquals(1000, productos.stream()
                .filter(p -> p.getNombre().startsWith("Producto para listar "))
                .count());
    }
}