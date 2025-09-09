# Entrega — Backend Tickets API

Proyecto: **tickets-api** (Spring Boot 3 + JPA + PostgreSQL + REST + GraphQL)  
Incluye: Docker para BD, Swagger UI, tests (Service + Controller), colección Postman y archivo `.http` para VS Code.

## Requisitos previos
- **Java 17+** (probado con Java 21)
- **Maven 3.9+**
- **Docker** con **Docker Compose**
- (Opcional) VS Code con extensión **REST Client**

## Cómo ejecutar
1) **Base de datos** (desde la raíz del proyecto):
```bash
docker compose up -d
```
2) **Aplicación**:
```bash
mvn spring-boot:run
```
3) **Verificación rápida**
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- REST health (ejecutar un CRUD):
  - Crear:
    ```bash
    curl -X POST http://localhost:8080/api/tickets       -H "Content-Type: application/json"       -d '{"username":"javier","status":"OPEN"}'
    ```
  - Listar paginado:
    ```bash
    curl "http://localhost:8080/api/tickets?page=0&size=5"
    ```
- GraphQL: `POST http://localhost:8080/graphql`  
  Ejemplo (body JSON):
  ```json
  {"query":"query($st:String){ tickets(status:$st, page:0, size:5){ content { id username status } totalElements } }","variables":{"st":"OPEN"}}
  ```

## Estructura / Puntos valorados
- **CRUD Tickets** con paginación y filtros (`status`, `username`).
- **Entidad** con `id`, `username`, `status`, `createdAt`, `updatedAt`.
- **REST** + **Swagger UI**.
- **GraphQL** (`/graphql`) + (opcional) **GraphiQL** (`/graphiql` si se habilita).
- **Docker** para PostgreSQL.
- **Tests** unitarios para Service y Web (MockMvc).

## Configuración clave
- `pom.xml` — compilar con Java 17 y publicar nombres de parámetros:
```xml
<plugin>
  <groupId>org.apache.maven.plugins</groupId>
  <artifactId>maven-compiler-plugin</artifactId>
  <version>3.13.0</version>
  <configuration>
    <release>17</release>
    <parameters>true</parameters>
  </configuration>
</plugin>
```
- `application.yml`
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/ticketsdb
    username: tickets
    password: tickets
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true
    open-in-view: false  # opcional
  graphql:
    path: /graphql
    graphiql:
      enabled: true       # opcional
server:
  port: 8080
springdoc:
  api-docs:
    path: /v3/api-docs
  swagger-ui:
    path: /swagger-ui
```
- Esquema GraphQL en `src/main/resources/graphql/schema.graphqls` (nota: `totalElements: Int!`).

## Uso de Postman / VS Code
- **Postman**: importar `tools/tickets-api.postman_collection.json`. Ejecutar “REST - Create Ticket” para setear `ticketId` y luego “Get/Update/Delete”.
- **VS Code**: abrir `tools/tickets-api.http` y usar “Send Request” en cada bloque. El `ticketId` se actualiza tras crear.

## Troubleshooting
- **404 /graphql** → mover `schema.graphqls` a `src/main/resources/graphql/` o configurar `spring.graphql.schema.locations`.
- **"'-parameters' flag"** → asegurarse de `<parameters>true</parameters>` y/o usar nombres explícitos en `@PathVariable("id")` y `@RequestParam(name="...")`.
- **Puerto 5432 en uso** → cambiar mapeo en `docker-compose.yml` a `5433:5432` y ajustar `spring.datasource.url`.
- **Windows/WSL** → abrir Docker Desktop y `docker context use desktop-linux`.

¡Listo para evaluación! ✅
