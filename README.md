# 🧾 Gestión Comercial - Backend

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen)
![JWT](https://img.shields.io/badge/Auth-JWT-blue)
![SQL Server](https://img.shields.io/badge/Database-SQLServer-red)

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