package cl.duoc.producto.service.impl;

import cl.duoc.producto.dto.ProductoDTO;
import cl.duoc.producto.exception.RecursoNoEncontradoException;
import cl.duoc.producto.model.Producto;
import cl.duoc.producto.repository.ProductoRepository;
import cl.duoc.producto.service.ProductoService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación de la lógica de negocio de productos.
 *
 * El service concentra las reglas del dominio y orquesta el acceso a datos
 * a través del repository. El controller nunca habla directamente con el
 * repository: siempre pasa por aquí.
 */
@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    /**
     * Inyección de dependencias por constructor (recomendada).
     * Spring entrega automáticamente la instancia del repository.
     */
    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    @Override
    public Producto obtenerPorId(Long id) {
        // Si no existe, se lanza una excepción que el handler convierte en 404.
        return productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un producto con id " + id));
    }

    @Override
    public List<Producto> listarPorCategoria(String categoria) {
        return productoRepository.findByCategoria(categoria);
    }

    @Override
    public Producto crear(ProductoDTO dto) {
        // Se traduce el DTO validado a una entidad antes de persistir.
        Producto producto = new Producto(
                dto.getNombre(),
                dto.getDescripcion(),
                dto.getPrecio(),
                dto.getStock(),
                dto.getCategoria()
        );
        return productoRepository.save(producto);
    }

    @Override
    public Producto actualizar(Long id, ProductoDTO dto) {
        // Regla de negocio: solo se puede actualizar un producto que exista.
        Producto existente = obtenerPorId(id);
        existente.setNombre(dto.getNombre());
        existente.setDescripcion(dto.getDescripcion());
        existente.setPrecio(dto.getPrecio());
        existente.setStock(dto.getStock());
        existente.setCategoria(dto.getCategoria());
        return productoRepository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        // Se valida la existencia antes de eliminar para devolver 404 si corresponde.
        Producto existente = obtenerPorId(id);
        productoRepository.delete(existente);
    }
}
