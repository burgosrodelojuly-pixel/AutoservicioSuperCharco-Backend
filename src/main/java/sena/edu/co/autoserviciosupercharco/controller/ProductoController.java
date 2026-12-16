package sena.edu.co.autoserviciosupercharco.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sena.edu.co.autoserviciosupercharco.model.Producto;
import sena.edu.co.autoserviciosupercharco.service.ProductoService;

@RestController
@CrossOrigin(origins = {
	    "http://localhost:5173",
	    "http://localhost:8080",
	    "https://burgosrodelojuly-pixel.github.io"
	})
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    
    @GetMapping
    public List<Producto> listarProductos() {
        return productoService.listarProductos();
    }
    
    @GetMapping("/{id}")
    public Producto buscarProductoPorId(@PathVariable Long id) {
        return productoService.buscarProductoPorId(id);
    }

    
    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto) {
        return productoService.guardarProducto(producto);
    }

    
    @PutMapping("/{id}")
    public Producto actualizarProducto(
            @PathVariable Long id,
            @RequestBody Producto producto) {

        return productoService.actualizarProducto(id, producto);
    }

    
    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable Long id) {

        productoService.eliminarProducto(id);

        return "Producto eliminado correctamente";
    }
}