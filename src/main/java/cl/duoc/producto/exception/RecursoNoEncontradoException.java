package cl.duoc.producto.exception;

/**
 * Excepción lanzada cuando no se encuentra un producto solicitado.
 * El {@link GlobalExceptionHandler} la traduce a una respuesta HTTP 404.
 */
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
