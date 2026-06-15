package cl.duoc.producto.service;

import cl.duoc.producto.dto.ProductoDTO;
import cl.duoc.producto.exception.RecursoNoEncontradoException;
import cl.duoc.producto.model.Producto;
import cl.duoc.producto.repository.ProductoRepository;
import cl.duoc.producto.service.impl.ProductoServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias del ProductoService usando Mockito.
 *
 * Se simula (mock) el repositorio para probar la lógica de negocio de forma
 * aislada, sin necesidad de una base de datos real. Se usa la estructura
 * Given-When-Then.
 */
@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoServiceImpl productoService;

    @Test
    void listarTodos_debeRetornarListaDeProductos() {
        // Given: el repositorio devuelve dos productos
        List<Producto> esperados = Arrays.asList(
                new Producto(1L, "Teclado", "desc", 29990.0, 10, "Periféricos"),
                new Producto(2L, "Mouse", "desc", 14990.0, 20, "Periféricos"));
        when(productoRepository.findAll()).thenReturn(esperados);

        // When
        List<Producto> resultado = productoService.listarTodos();

        // Then
        assertEquals(2, resultado.size());
        verify(productoRepository, times(1)).findAll();
    }

    @Test
    void obtenerPorId_cuandoExiste_debeRetornarProducto() {
        // Given
        Producto producto = new Producto(1L, "Teclado", "desc", 29990.0, 10, "Periféricos");
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        // When
        Producto resultado = productoService.obtenerPorId(1L);

        // Then
        assertEquals("Teclado", resultado.getNombre());
    }

    @Test
    void obtenerPorId_cuandoNoExiste_debeLanzarExcepcion() {
        // Given: el repositorio no encuentra el producto
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        // When + Then: se espera la excepción de recurso no encontrado
        assertThrows(RecursoNoEncontradoException.class,
                () -> productoService.obtenerPorId(99L));
    }

    @Test
    void crear_debeGuardarYRetornarProducto() {
        // Given
        ProductoDTO dto = new ProductoDTO("Monitor", "Full HD", 99990.0, 5, "Monitores");
        Producto guardado = new Producto(1L, "Monitor", "Full HD", 99990.0, 5, "Monitores");
        when(productoRepository.save(any(Producto.class))).thenReturn(guardado);

        // When
        Producto resultado = productoService.crear(dto);

        // Then
        assertEquals("Monitor", resultado.getNombre());
        verify(productoRepository, times(1)).save(any(Producto.class));
    }

    @Test
    void eliminar_cuandoExiste_debeLlamarDelete() {
        // Given
        Producto producto = new Producto(1L, "Teclado", "desc", 29990.0, 10, "Periféricos");
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        // When
        productoService.eliminar(1L);

        // Then
        verify(productoRepository, times(1)).delete(producto);
    }
}
