package cl.duoc.producto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del microservicio de Productos.
 *
 * La anotación {@code @SpringBootApplication} habilita la autoconfiguración,
 * el escaneo de componentes (controllers, services, repositories) y la
 * configuración basada en {@code application.yml}.
 */
@SpringBootApplication
public class ProductoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductoApplication.class, args);
    }
}
