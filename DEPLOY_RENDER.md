# Guía de Despliegue en Render — producto-service

Este microservicio queda listo para subirse a Render con **PostgreSQL** (para que los datos persistan). Hay dos caminos: el **automático** (recomendado) y el **manual** (el del documento del curso). Elige uno.

---

## Antes de empezar

1. Sube el proyecto a un repositorio de GitHub.
2. Ten una cuenta en [Render](https://render.com).

El proyecto ya incluye lo necesario: `Dockerfile`, `render.yaml`, `system.properties` y la configuración por variables de entorno.

---

## Camino A — Automático con Blueprint (recomendado)

Render lee el archivo `render.yaml` y crea **todo solo**: la base de datos PostgreSQL, el servicio web y la conexión entre ambos.

1. En Render: **New +** → **Blueprint**.
2. Conecta tu cuenta de GitHub y selecciona el repositorio.
3. Render detecta `render.yaml` y muestra los recursos que va a crear (la base `bd-productos` y el servicio `producto-service`).
4. Presiona **Apply**.
5. Espera a que el build de Docker termine. Listo: las variables `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER` y `DB_PASSWORD` quedan conectadas automáticamente.

---

## Camino B — Manual (paso a paso, como el documento del curso)

### 1. Crear la base de datos PostgreSQL

- **New +** → **PostgreSQL**.
- Name: `bd-productos` · Database: `productosdb` · User: `productosuser` · Region: `Oregon` · Plan: Free.
- **Create**. Render te dará: Host, Port, Database, Username, Password e *Internal Database URL*. Guárdalos.

### 2. Crear el Web Service

- **New +** → **Web Service** → conecta el repositorio de GitHub.
- Runtime: **Docker** (Render detecta el `Dockerfile` automáticamente; no necesitas Build/Start command).

> Si prefieres NO usar Docker, elige Runtime **Java** y usa:
> - Build Command: `./mvnw clean package -DskipTests`
> - Start Command: `java -jar target/producto-service-1.0.0.jar`
> (Para esta opción necesitas el Maven Wrapper `mvnw` en el repo).

### 3. Configurar las Variables de Entorno

En la pestaña **Environment** del Web Service agrega estas tres variables, copiando los datos de tu PostgreSQL de Render:

| Variable | Valor |
|----------|-------|
| `DB_URL` | `jdbc:postgresql://HOST:PORT/productosdb` |
| `DB_USER` | `productosuser` |
| `DB_PASSWORD` | *(la contraseña que entregó Render)* |

> **Cómo armar `DB_URL`:** toma el *Host* y el *Port* de tu base y construye:
> `jdbc:postgresql://<HOST>:<PORT>/productosdb`
> Si el servicio web y la base están ambos en Render, usa el **Internal Host** (es más rápido y seguro).

### 4. Desplegar

Guarda. Render hará el build y el deploy. Cuando el estado sea **Live**, tu API estará disponible.

---

## Probar el despliegue

Render te da una URL del tipo `https://producto-service-xxxx.onrender.com`.

- **Swagger:** `https://producto-service-xxxx.onrender.com/swagger-ui.html`
- **Listar (GET):** `https://producto-service-xxxx.onrender.com/api/productos`
- **Crear (POST):** `https://producto-service-xxxx.onrender.com/api/productos`

```json
{
  "nombre": "Notebook Lenovo",
  "descripcion": "Core i5, 8GB RAM",
  "precio": 599990,
  "stock": 10,
  "categoria": "Computadores"
}
```

Para verificar la **persistencia**: crea un producto, espera a que el servicio se reinicie (o reinícialo manualmente) y vuelve a hacer GET. El producto debe seguir ahí, porque está en PostgreSQL.

---

## Notas

- El plan Free de Render "duerme" el servicio tras inactividad; la primera petición puede tardar unos segundos en responder.
- `ddl-auto: update` crea/mantiene la tabla sin borrar datos.
- Para correr en local con H2 (sin instalar PostgreSQL): `mvn spring-boot:run -Dspring-boot.run.profiles=local`.
