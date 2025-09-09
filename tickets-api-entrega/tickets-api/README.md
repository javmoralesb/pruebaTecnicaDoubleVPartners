# Tickets API — Spring Boot 3 (REST + GraphQL)

CRUD de tickets con paginación y filtros. Incluye Swagger UI, GraphQL, tests, y base de datos PostgreSQL en Docker.

## Requisitos
- Java 17+ (probado con Java 21)
- Maven 3.9+
- Docker Desktop (o Docker Engine + Compose)

## Cómo ejecutar
```bash
docker compose up -d
mvn spring-boot:run
```
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- GraphQL: POST http://localhost:8080/graphql (opcional) — GraphiQL en http://localhost:8080/graphiql

## Endpoints REST (ejemplos cURL)
```bash
# Crear
curl -X POST http://localhost:8080/api/tickets -H "Content-Type: application/json" -d '{"username":"javier","status":"OPEN"}'

# Listar (page & size)
curl "http://localhost:8080/api/tickets?page=0&size=5"

# Filtrar por status
curl "http://localhost:8080/api/tickets?status=OPEN&page=0&size=10"

# Filtrar por usuario
curl "http://localhost:8080/api/tickets?username=javier&page=0&size=10"

# Obtener por id
curl http://localhost:8080/api/tickets/1

# Actualizar
curl -X PUT http://localhost:8080/api/tickets/1 -H "Content-Type: application/json" -d '{"username":"javier.actualizado","status":"CLOSED"}'

# Eliminar
curl -X DELETE http://localhost:8080/api/tickets/1
```

## GraphQL (opcional, valorado)
```graphql
query {
  tickets(status: "OPEN", page: 0, size: 5) {
    content { id username status }
    totalElements totalPages number size
  }
}
```
```graphql
mutation { createTicket(username:"javier", status:"OPEN") { id username status } }
```

## Tests
```bash
mvn -q test
```

---

## Cómo evaluar (guía rápida)
1. `docker compose up -d` → Postgres ok en 5432.
2. `mvn spring-boot:run` → App en 8080 (ver logs “Tomcat initialized…”).
3. Swagger: crear un ticket (POST `/api/tickets`) y obtener el `id`.
4. Listar con `page/size` y filtrar por `status` y `username`.
5. Get/Update/Delete por `id`.
6. (Opcional) GraphQL: ejecutar `tickets(status:"OPEN", page:0, size:5)` y `createTicket`.
7. Ejecutar `mvn test` (ver pruebas de Service y Controller pasando).
8. Revisar código y estructura (entidad con `id/username/status/createdAt/updatedAt`).

### Material de apoyo
En la carpeta `../tools/` adjunto:
- `tickets-api.postman_collection.json` (Postman)
- `tickets-api.http` (VS Code REST Client)

> Si el evaluador prefiere cambiar puertos o credenciales, ajustar `src/main/resources/application.yml`.
