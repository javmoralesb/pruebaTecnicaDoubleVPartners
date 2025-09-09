# Checklist de Validación (Evaluador)

- [ ] Levanté PostgreSQL con `docker compose up -d` (contenedor sano).
- [ ] La app arrancó con `mvn spring-boot:run` en puerto 8080.
- [ ] Swagger UI abre en `http://localhost:8080/swagger-ui/index.html`.
- [ ] **Crear Ticket (REST)** devuelve 200 e `id` autogenerado.
- [ ] **Listar (REST)** soporta `page` y `size`; filtros `status`/`username` funcionan.
- [ ] **Get/Update/Delete (REST)** por `id` funcionan.
- [ ] **GraphQL** en `/graphql`:
  - [ ] `tickets(status:"OPEN", page:0, size:5)` devuelve `content` y `totalElements`.
  - [ ] `createTicket(...)` devuelve `id`.
- [ ] Tests compilan y pasan con `mvn test`.
- [ ] Código limpio, estructura clara y README/ENTREGA presentes.
