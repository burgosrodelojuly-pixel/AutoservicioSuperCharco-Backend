package sena.edu.co.autoserviciosupercharco.service;

import java.util.List;

import org.springframework.stereotype.Service;

import sena.edu.co.autoserviciosupercharco.model.Producto;
import sena.edu.co.autoserviciosupercharco.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }
    
    public Producto buscarProductoPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    
    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    
    public Producto actualizarProducto(Long id, Producto producto) {

        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        productoExistente.setNombre(producto.getNombre());
        productoExistente.setCategoria(producto.getCategoria());
        productoExistente.setPrecio(producto.getPrecio());
        productoExistente.setStock(producto.getStock());

        return productoRepository.save(productoExistente);
    }

    
    public void eliminarProducto(Long id) {

        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado");
        }

        productoRepository.deleteById(id);
    }
}