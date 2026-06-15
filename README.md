# Microservicio Producto (producto-service)

Microservicio REST de gestión de productos para el proyecto de Arquitectura de Microservicios (DSY1103). Implementa el patrón **CSR (Controller–Service–Repository/Model)** con **Spring Boot 3**, **Maven** y **sin Lombok**. Está listo para desplegarse en **Render con PostgreSQL** y para correr en **local con H2**.

## Tecnologías

- Java 21
- Spring Boot 3.3.4 (Web, Data JPA, Validation)
- PostgreSQL (despliegue en Render) / H2 en memoria (perfil local)
- Swagger / OpenAPI (springdoc)
- JUnit 5 + Mockito + JaCoCo
- Docker (para el despliegue en Render)

## Estructura del proyecto (patrón CSR)

```
producto-service/
├── pom.xml
├── Dockerfile                  # Build + ejecución para Render
├── render.yaml                 # Blueprint: crea Postgres + Web Service
├── system.properties           # Java 21 (runtime nativo de Render)
├── DEPLOY_RENDER.md            # Guía de despliegue paso a paso
└── src
    ├── main
    │   ├── java/cl/duoc/producto
    │   │   ├── ProductoApplication.java
    │   │   ├── controller/ProductoController.java    # CONTROLLER
    │   │   ├── service/ProductoService.java          # SERVICE (interfaz)
    │   │   ├── service/impl/ProductoServiceImpl.java # SERVICE (lógica)
    │   │   ├── repository/ProductoRepository.java    # REPOSITORY
    │   │   ├── model/Producto.java                   # MODEL
    │   │   ├── dto/ProductoDTO.java                  # DTO + validaciones
    │   │   └── exception/                            # Manejo de errores
    │   └── resources
    │       ├── application.yml          # Config por defecto (Render/Postgres)
    │       ├── application-local.yml    # Perfil local (H2)
    │       └── data.sql                 # Datos de ejemplo (solo perfil local)
    └── test/java/cl/duoc/producto/service
        └── ProductoServiceTest.java     # Pruebas unitarias (Mockito)
```

## Ejecutar en local (H2, sin instalar PostgreSQL)

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

Disponible en `http://localhost:8080`.

## Ejecutar en local contra PostgreSQL

Define las variables `DB_URL`, `DB_USER`, `DB_PASSWORD` (o `DB_HOST`/`DB_PORT`/`DB_NAME`) y ejecuta:

```bash
mvn spring-boot:run
```

## Desplegar en Render

Ver **[DEPLOY_RENDER.md](DEPLOY_RENDER.md)**. Resumen: subir a GitHub → en Render usar **Blueprint** (lee `render.yaml`) o crear PostgreSQL + Web Service (Docker) manualmente y definir las variables de entorno.

## Endpoints principales

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/productos` | Lista todos los productos |
| GET | `/api/productos?categoria=Periféricos` | Filtra por categoría |
| GET | `/api/productos/{id}` | Obtiene un producto por id |
| POST | `/api/productos` | Crea un producto |
| PUT | `/api/productos/{id}` | Actualiza un producto |
| DELETE | `/api/productos/{id}` | Elimina un producto |

### Ejemplo de cuerpo (POST / PUT)

```json
{
  "nombre": "Webcam HD",
  "descripcion": "Webcam 1080p con micrófono",
  "precio": 24990,
  "stock": 40,
  "categoria": "Periféricos"
}
```

## Recursos útiles

- **Swagger UI:** `/swagger-ui.html`
- **OpenAPI JSON:** `/v3/api-docs`
- **Consola H2 (solo perfil local):** `/h2-console` — JDBC URL `jdbc:h2:mem:productodb`, usuario `sa`, sin contraseña.

## Pruebas y cobertura

```bash
mvn test
```

Reporte JaCoCo en `target/site/jacoco/index.html`.

## Variables de entorno

| Variable | Descripción | Ejemplo |
|----------|-------------|---------|
| `DB_URL` | URL JDBC completa de PostgreSQL | `jdbc:postgresql://host:5432/productosdb` |
| `DB_USER` | Usuario de la base | `productosuser` |
| `DB_PASSWORD` | Contraseña | `********` |
| `PORT` | Puerto (lo entrega Render) | `8080` |

> Alternativa al `DB_URL`: definir `DB_HOST`, `DB_PORT` y `DB_NAME` por separado (es lo que hace `render.yaml` automáticamente).

## Notas

- No se usa Lombok: getters, setters y constructores están escritos explícitamente.
- En producción `ddl-auto: update` conserva los datos entre reinicios.
- Para integrarlo al ecosistema, registra su ruta en el API Gateway (ej.: `/api/productos/**` → `producto-service`).
