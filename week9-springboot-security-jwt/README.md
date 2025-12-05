# Week 9 - Advanced Spring Boot Features (Security + JWT)

This project demonstrates:
- Spring Security configuration
- JWT Authentication (register/login)
- Role-based access (USER, ADMIN)
- Global exception handling and validation
- Swagger (OpenAPI) documentation
- H2 in-memory database (easy to run)
- Basic unit test examples

## Run
```bash
mvn spring-boot:run
```
App runs at http://localhost:8080
Swagger UI: http://localhost:8080/swagger-ui/index.html

## Endpoints
- POST /api/auth/register
- POST /api/auth/login
- GET /api/admin/hello  (requires ROLE_ADMIN)
- GET /api/user/hello   (requires ROLE_USER or ROLE_ADMIN)
