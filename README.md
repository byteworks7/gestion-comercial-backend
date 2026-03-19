# 🧾 Gestión Comercial - Backend

API REST desarrollada con Spring Boot para la gestión comercial de una empresa.

## 🚀 Tecnologías

- Java 17
- Spring Boot
- Spring Security + JWT
- SQL Server
- JPA / Hibernate

## 🔐 Autenticación

El sistema usa JWT para autenticación.

### Login

POST `/api/auth/login`

```json
{
  "username": "admin",
  "password": "admin123"
}