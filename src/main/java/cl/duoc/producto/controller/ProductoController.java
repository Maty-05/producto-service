package cl.duoc.producto.controller;

import cl.duoc.producto.dto.ProductoDTO;
import cl.duoc.producto.model.Producto;
import cl.duoc.producto.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Capa CONTROLLER del patrón CSR.
 *
 * Expone los endpoints REST y solo orquesta: recibe la petición, delega en
 * el service y devuelve la respuesta HTTP. No contiene lógica de negocio.
 */
@RestController
@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "Operaciones CRUD del microservicio de productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    @Operation(summary = "Listar productos",
            description = "Devuelve todos los productos o filtra por categoría si se entrega el parámetro.")
    public ResponseEntity<List<Producto>> listar(@RequestParam(required = false) String categoria) {
        List<Producto> productos = (categoria != null)
                ? productoService.listarPorCategoria(categoria)
                : productoService.listarTodos();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por id",
            description = "Devuelve un producto específico. Responde 404 si no existe.")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear producto",
            description = "Crea un nuevo producto. Valida los datos de entrada.")
    public ResponseEntity<Producto> crear(@Valid @RequestBody ProductoDTO dto) {
        Producto creado = productoService.crear(dto);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto",
            description = "Actualiza un producto existente. Responde 404 si no existe.")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @Valid @RequestBody ProductoDTO dto) {
        return ResponseEntity.ok(productoService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto",
            description = "Elimina un producto por su id. Responde 404 si no existe.")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
