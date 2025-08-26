# Spring Boot REST API with JWT, H2/Postgres, Flyway & Swagger

Proyecto base con **Spring Boot 3**, **Maven**, **JWT**, **JPA/Hibernate**, **H2** (por defecto) o **PostgreSQL** con **Flyway**, **Swagger/OpenAPI**, y **tests con JUnit 5 + Mockito**.

## Requisitos
- Java 17+
- Maven 3.9+

## Ejecutar (H2 en memoria)
```bash
mvn spring-boot:run
```
H2 Console: `http://localhost:8080/h2-console` (JDBC URL por defecto: `jdbc:h2:mem:demo`)

Swagger UI: `http://localhost:8080/swagger-ui.html`

## Variables de entorno (ejemplos)
```bash
export PORT=8080
export JWT_SECRET="YFKTU^%DI&5dyri6ytk2"
export JWT_EXPIRATION_MS=3600000
# Para Postgres:
export SPRING_PROFILES_ACTIVE=postgres
export DATASOURCE_URL="jdbc:postgresql://localhost:5432/demo"
export DATASOURCE_USERNAME="postgres"
export DATASOURCE_PASSWORD="postgres"
```

## Ejecutar con PostgreSQL + Flyway
```bash
export SPRING_PROFILES_ACTIVE=postgres
mvn spring-boot:run
```
Flyway aplicará migraciones de `src/main/resources/db/migration`.

## Endpoints principales

### Auth
- **POST** `/api/auth/register` — Registro
- **POST** `/api/auth/login` — Login (retorna JWT)

### Users
- **GET** `/api/users/me` — Datos del usuario autenticado

### Products (CRUD protegido con JWT)
- **GET** `/api/products`
- **GET** `/api/products/{id}`
- **POST** `/api/products`
- **PUT** `/api/products/{id}`
- **DELETE** `/api/products/{id}`

## Ejemplos curl

### Registro
```bash
curl -X POST http://localhost:8080/api/auth/register   -H "Content-Type: application/json"   -d '{"fullName":"Daniel Gloria","email":"daniel@example.com","password":"Secret123","role":"USER"}'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login   -H "Content-Type: application/json"   -d '{"email":"daniel@example.com","password":"Secret123"}'
# Respuesta: {"accessToken":"<JWT>","expiresInMs":0}
```

Guarda el token en una variable:
```bash
TOKEN="<JWT>"
```

### Crear producto
```bash
curl -X POST http://localhost:8080/api/products   -H "Authorization: Bearer $TOKEN"   -H "Content-Type: application/json"   -d '{"name":"Laptop","description":"Ultrabook","price":1999.99}'
```

### Listar productos
```bash
curl -X GET http://localhost:8080/api/products   -H "Authorization: Bearer $TOKEN"
```

### Obtener por id
```bash
curl -X GET http://localhost:8080/api/products/1   -H "Authorization: Bearer $TOKEN"
```

### Actualizar
```bash
curl -X PUT http://localhost:8080/api/products/1   -H "Authorization: Bearer $TOKEN"   -H "Content-Type: application/json"   -d '{"name":"Laptop Pro","description":"16GB RAM","price":2499.99}'
```

### Eliminar
```bash
curl -X DELETE http://localhost:8080/api/products/1   -H "Authorization: Bearer $TOKEN"
```

## Estructura del proyecto
```
spring-boot-rest-jwt
├─ src/main/java/com/example/restjwt
│  ├─ Application.java
│  ├─ config/ (Security, OpenAPI)
│  ├─ security/ (JWT service + filter)
│  ├─ controller/ (Auth, Product, User)
│  ├─ service/ (AuthService, ProductService)
│  ├─ repository/ (UserRepository, ProductRepository)
│  ├─ model/ (User, Role, Product)
│  └─ exception/ (handler + custom exceptions)
├─ src/main/resources
│  ├─ application.properties (H2)
│  ├─ application-postgres.properties (Postgres + Flyway)
│  └─ db/migration/V1__init.sql
└─ src/test/java/com/example/restjwt
   ├─ security/JwtServiceTest.java
   ├─ service/ProductServiceTest.java
   └─ controller/ProductControllerTest.java
```

## Notas de seguridad
- Cambia `JWT_SECRET` por una clave segura (mínimo 32 bytes).
- Considera rotación de tokens y refresh tokens según tu caso.
- Configura CORS si exponen esta API a front-ends en dominios distintos.

## Licencia
MIT
