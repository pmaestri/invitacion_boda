# Spring Invitados (PostgreSQL + JPA/Hibernate)

Proyecto Java Spring Boot listo para usar con una clase de dominio **Invitado**,
su **Repository**, **Service** y **Controller**. Persistencia con **Spring Data JPA / Hibernate** y DB **PostgreSQL**.

## Requisitos
- Java 17+
- Maven 3.9+
- Docker (opcional, para levantar PostgreSQL rápidamente)

## Configuración rápida

1. Opcional: levanta PostgreSQL con Docker:
   ```bash
   docker compose up -d
   ```

2. Ajusta credenciales en `src/main/resources/application.properties` si es necesario.

3. Ejecuta la app:
   ```bash
   ./mvnw spring-boot:run
   ```
   o con Maven instalado:
   ```bash
   mvn spring-boot:run
   ```

La app arranca en `http://localhost:8080`.

## Endpoints REST

- `GET /api/invitados` — lista todos.
- `GET /api/invitados/{id}` — obtiene por id.
- `POST /api/invitados` — crea (JSON en el body).
- `PUT /api/invitados/{id}` — actualiza.
- `DELETE /api/invitados/{id}` — elimina.

Ejemplo JSON:
```json
{
  "nombre": "Ana",
  "apellido": "García",
  "asistire": true,
  "cancion": "Mi Canción Favorita"
}
```

El campo `updated` se actualiza automáticamente en inserts/updates.

## Docker Compose (Postgres)
Incluido un `docker-compose.yml` para levantar una DB local.

## Notas
- `spring.jpa.hibernate.ddl-auto=update` crea/actualiza tablas automáticamente en desarrollo.
- Ajusta CORS si tienes un frontend en otro puerto.

## OpenAPI / Swagger UI
Con `springdoc-openapi` ya puedes ver y probar la API desde el navegador:
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Especificación JSON: `http://localhost:8080/v3/api-docs`
