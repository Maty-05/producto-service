package cl.duoc.producto.service;

import cl.duoc.producto.dto.ProductoDTO;
import cl.duoc.producto.model.Producto;

import java.util.List;

/**
 * Capa SERVICE del patrón CSR: define el contrato con las reglas de negocio.
 *
 * Trabajar contra una interfaz (y no contra la implementación) facilita las
 * pruebas unitarias con mocks y desacopla el controller de la lógica concreta.
 */
public interface ProductoService {

    /** Obtiene todos los productos registrados. */
    List<Producto> listarTodos();

    /** Obtiene un producto por su id o lanza excepción si no existe. */
    Producto obtenerPorId(Long id);

    /** Lista los productos de una categoría. */
    List<Producto> listarPorCategoria(String categoria);

    /** Crea un nuevo producto a partir de los datos validados del DTO. */
    Producto crear(ProductoDTO dto);

    /** Actualiza un producto existente. */
    Producto actualizar(Long id, ProductoDTO dto);

    /** Elimina un producto por su id. */
    void eliminar(Long id);
}
