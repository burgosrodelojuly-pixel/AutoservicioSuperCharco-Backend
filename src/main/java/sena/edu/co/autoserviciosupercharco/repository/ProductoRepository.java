package sena.edu.co.autoserviciosupercharco.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sena.edu.co.autoserviciosupercharco.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}