package co.edu.unicauca.jgna.product.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.edu.unicauca.jgna.product.entity.Producto;
import co.edu.unicauca.jgna.product.service.ProductoService;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

	private final ProductoService productoService;

	/**
	 * Inyección de dependencias mediante constructor.
	 * 
	 * Spring Boot detecta automáticamente este constructor y realiza la inyección
	 * del ProductoService. Esta es la forma recomendada de inyección de
	 * dependencias porque:
	 * - Hace las dependencias explícitas e inmutables (final)
	 * - Facilita las pruebas unitarias
	 * - No requiere anotaciones adicionales como @Autowired (aunque también
	 * funcionaría)
	 * 
	 * @param productoService Servicio inyectado por Spring para operaciones de
	 *                        negocio
	 */
	public ProductoController(ProductoService productoService) {
		this.productoService = productoService;
	}

	/**
	 * Obtiene todos los productos
	 * 
	 * @return Lista de todos los productos con código HTTP 200
	 */
	@GetMapping
	public ResponseEntity<List<Producto>> getAllProductos() {
		List<Producto> productos = productoService.findAll();
		return ResponseEntity.ok(productos);
	}

	/**
	 * Obtiene un producto por su ID
	 * 
	 * @param id ID del producto a buscar
	 * @return Producto encontrado con código HTTP 200, o HTTP 404 si no existe
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Producto> getProductoById(@PathVariable Long id) {
		Optional<Producto> producto = productoService.findById(id);
		return producto.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	/**
	 * Crea un nuevo producto
	 * 
	 * @param producto Producto a crear (recibido en el cuerpo de la petición)
	 * @return Producto creado con código HTTP 201
	 */
	@PostMapping
	public ResponseEntity<Producto> createProducto(@RequestBody Producto producto) {
		Producto productoGuardado = productoService.save(producto);
		return ResponseEntity.status(HttpStatus.CREATED).body(productoGuardado);
	}

	/**
	 * Actualiza un producto existente
	 * 
	 * @param id       ID del producto a actualizar
	 * @param producto Producto con los datos actualizados (recibido en el cuerpo
	 *                 de la petición)
	 * @return Producto actualizado con código HTTP 200, o HTTP 404 si no existe
	 */
	@PutMapping("/{id}")
	public ResponseEntity<Producto> updateProducto(@PathVariable Long id, @RequestBody Producto producto) {
		Optional<Producto> productoExistente = productoService.findById(id);

		if (productoExistente.isPresent()) {
			producto.setId(id); // Aseguramos que el ID coincida
			Producto productoActualizado = productoService.save(producto);
			return ResponseEntity.ok(productoActualizado);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	/**
	 * Elimina un producto por su ID
	 * 
	 * @param id ID del producto a eliminar
	 * @return Código HTTP 204 (No Content) si se eliminó correctamente, o HTTP 404
	 *         si no existe
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
		Optional<Producto> producto = productoService.findById(id);

		if (producto.isPresent()) {
			productoService.deleteById(id);
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}

