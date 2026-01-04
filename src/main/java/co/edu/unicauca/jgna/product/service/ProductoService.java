package co.edu.unicauca.jgna.product.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import co.edu.unicauca.jgna.product.entity.Producto;
import co.edu.unicauca.jgna.product.repository.ProductoRepository;

@Service
public class ProductoService {

	private final ProductoRepository productoRepository;
    
    // Inyectamos el repositorio para poder usar sus métodos
	public ProductoService(ProductoRepository productoRepository) {
		this.productoRepository = productoRepository;
	}

	/**
	 * Encuentra todos los productos
	 * 
	 * @return Lista de todos los productos
	 */
	public List<Producto> findAll() {
		return productoRepository.findAll();
	}

	/**
	 * Encuentra un producto por su ID
	 * 
	 * @param id ID del producto a buscar
	 * @return Optional que contiene el producto si existe, o vacío si no existe
	 */
	public Optional<Producto> findById(Long id) {
		return productoRepository.findById(id);
	}

	/**
	 * Guarda un producto (crea uno nuevo o actualiza uno existente)
	 * 
	 * @param producto Producto a guardar
	 * @return Producto guardado
	 */
	public Producto save(Producto producto) {
		return productoRepository.save(producto);
	}

	/**
	 * Elimina un producto por su ID
	 * 
	 * @param id ID del producto a eliminar
	 */
	public void deleteById(Long id) {
		productoRepository.deleteById(id);
	}

}

