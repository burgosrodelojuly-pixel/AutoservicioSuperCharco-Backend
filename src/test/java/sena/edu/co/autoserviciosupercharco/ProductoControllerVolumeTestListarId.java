package sena.edu.co.autoserviciosupercharco;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import sena.edu.co.autoserviciosupercharco.controller.ProductoController;
import sena.edu.co.autoserviciosupercharco.model.Producto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(classes = AutoservicioSuperCharcoApplication.class)
public class ProductoControllerVolumeTestListarId {

    @Autowired
    private ProductoController productoController;

    @Test
    public void testListarProductoPorIdVolumen() {

        int numeroRegistros = 1000;

        for (int i = 1; i <= numeroRegistros; i++) {

            Producto producto = new Producto();
            producto.setNombre("Producto para consultar " + i);
            producto.setCategoria("Pruebas");
            producto.setPrecio(3000.0);
            producto.setStock(15);

            Producto guardado = productoController.guardarProducto(producto);

            Producto consultado = productoController.buscarProductoPorId(
                    guardado.getIdproducto());

            assertNotNull(consultado);
            assertEquals(guardado.getIdproducto(), consultado.getIdproducto());
        }
    }
}
