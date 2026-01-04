package co.edu.unicauca.jgna.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.unicauca.jgna.product.entity.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Spring Data JPA proporciona métodos como save(), findById(), findAll(), deleteById(), etc.
    // Al heredar de JpaRepository, ya tenemos acceso a todas estas funcionalidades.
}

