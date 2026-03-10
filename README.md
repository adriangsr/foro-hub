# 🗨️ ForoHub API

API REST desarrollada con **Java + Spring Boot** como parte del Challenge ForoHub de **Alura Latam**. Permite gestionar tópicos de un foro con autenticación JWT y arquitectura en capas.

---

## 🚀 Tecnologías

![Java](https://img.shields.io/badge/Java_17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_3.2-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)
![Flyway](https://img.shields.io/badge/Flyway-CC0200?style=for-the-badge&logo=flyway&logoColor=white)

- Java 17
- Spring Boot 3.2
- Spring Security + JWT (Auth0)
- Spring Data JPA + Hibernate
- MySQL
- Flyway (migraciones de base de datos)
- Lombok
- Bean Validation

---

## 📐 Arquitectura

El proyecto sigue una **arquitectura en capas**:

```
src/main/java/com/alura/forohub/
│
├── controller/         → Recibe y responde solicitudes HTTP
├── service/            → Lógica de negocio
├── repository/         → Acceso a base de datos (JPA)
├── domain/
│   ├── topico/         → Entidad, DTOs y enum de Tópico
│   └── usuario/        → Entidad y DTOs de Usuario
└── infra/
    ├── security/       → Configuración Spring Security, filtro JWT, TokenService
    └── exception/      → Manejo global de errores
```

---

## ⚙️ Configuración

### 1. Requisitos previos

- Java 17+
- MySQL 8+
- Maven 3.8+

### 2. Clonar el repositorio

```bash
git clone https://github.com/adriangsr/foro-hub
cd forohub
```

### 3. Crear la base de datos

```sql
CREATE DATABASE forohub;
```

### 4. Configurar `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forohub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password

api.security.secret=tu_secreto_jwt
api.security.expiration=7200000
```

> 💡 Las tablas se crean automáticamente con Flyway al iniciar la aplicación.

### 5. Ejecutar

```bash
mvn spring-boot:run
```

---

## 🔐 Autenticación

La API usa **JWT Bearer Token**. Para acceder a los endpoints de tópicos es necesario autenticarse primero.

### Iniciar sesión

```http
POST /login
Content-Type: application/json

{
  "login": "admin@forohub.com",
  "clave": "123456"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

Usa el token en todas las demás solicitudes:

```
Authorization: Bearer <token>
```

---

## 📋 Endpoints

### Tópicos

| Método | URI | Descripción | Auth |
|--------|-----|-------------|------|
| `POST` | `/topicos` | Registrar nuevo tópico | ✅ |
| `GET` | `/topicos` | Listar todos los tópicos | ✅ |
| `GET` | `/topicos/{id}` | Detalle de un tópico | ✅ |
| `PUT` | `/topicos/{id}` | Actualizar tópico | ✅ |
| `DELETE` | `/topicos/{id}` | Eliminar tópico | ✅ |

### Autenticación

| Método | URI | Descripción | Auth |
|--------|-----|-------------|------|
| `POST` | `/login` | Obtener token JWT | ❌ |

---

## 📦 Ejemplos de uso

### Crear tópico

```http
POST /topicos
Authorization: Bearer <token>
Content-Type: application/json

{
  "titulo": "Duda sobre Spring Security",
  "mensaje": "¿Cómo configuro un filtro JWT personalizado?",
  "autor": "juan@email.com",
  "curso": "Spring Boot"
}
```

**Respuesta `201 Created`:**
```json
{
  "id": 1,
  "titulo": "Duda sobre Spring Security",
  "mensaje": "¿Cómo configuro un filtro JWT personalizado?",
  "fechaCreacion": "2025-06-01T10:30:00",
  "status": "ABIERTO",
  "autor": "juan@email.com",
  "curso": "Spring Boot"
}
```

### Listar tópicos (con paginación)

```http
GET /topicos?page=0&size=10&sort=fechaCreacion
Authorization: Bearer <token>
```

### Actualizar tópico

```http
PUT /topicos/1
Authorization: Bearer <token>
Content-Type: application/json

{
  "status": "RESUELTO"
}
```

### Eliminar tópico

```http
DELETE /topicos/1
Authorization: Bearer <token>
```

**Respuesta `204 No Content`**

---

## ✅ Reglas de negocio

- Todos los campos (`titulo`, `mensaje`, `autor`, `curso`) son obligatorios al crear un tópico.
- No se permiten tópicos duplicados (mismo título **y** mensaje).
- Las mismas validaciones aplican al actualizar.
- Solo usuarios autenticados pueden operar sobre los tópicos.

---

## 🗂️ Estados de un tópico

| Status | Descripción |
|--------|-------------|
| `ABIERTO` | Recién creado (por defecto) |
| `NO_RESPONDIDO` | Sin respuestas aún |
| `RESUELTO` | Pregunta respondida |
| `CERRADO` | Tópico cerrado |

---

## ⚠️ Códigos de respuesta

| Código | Significado |
|--------|-------------|
| `200` | OK |
| `201` | Creado exitosamente |
| `204` | Eliminado exitosamente |
| `400` | Error de validación en campos |
| `401` | No autenticado / token inválido |
| `404` | Tópico no encontrado |
| `409` | Tópico duplicado |

---

## 👤 Usuario de prueba

La migración inicial crea un usuario listo para usar:

| Campo | Valor |
|-------|-------|
| login | `admin@forohub.com` |
| clave | `123456` |

---

## 📄 Licencia

Este proyecto fue desarrollado con fines educativos como parte del programa **Oracle Next Education (ONE)** en colaboración con **Alura Latam**.
