package cl.duoc.producto.repository;

import cl.duoc.producto.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Capa REPOSITORY del patrón CSR.
 *
 * Al extender {@link JpaRepository} se obtienen automáticamente las
 * operaciones CRUD (save, findById, findAll, deleteById, etc.) sin
 * necesidad de implementarlas.
 *
 * Spring Data JPA genera la consulta a partir del nombre del método.
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /** Busca todos los productos de una categoría específica. */
    List<Producto> findByCategoria(String categoria);

    /** Busca productos cuyo nombre contenga el texto indicado (sin distinguir mayúsculas). */
    List<Producto> findByNombreContainingIgnoreCase(String nombre);
}
