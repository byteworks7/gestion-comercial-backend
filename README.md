# 🏪 Sistema de Gestión Comercial e Inventario — API REST

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?style=flat-square&logo=springboot)
![SQL Server](https://img.shields.io/badge/SQL%20Server-2019-blue?style=flat-square&logo=microsoftsqlserver)
![JWT](https://img.shields.io/badge/Auth-JWT-yellow?style=flat-square&logo=jsonwebtokens)
![Swagger](https://img.shields.io/badge/Docs-Swagger-green?style=flat-square&logo=swagger)
![Angular](https://img.shields.io/badge/Frontend-Angular-red?style=flat-square&logo=angular)
![Chart.js](https://img.shields.io/badge/Charts-Chart.js-ff6384?style=flat-square&logo=chartdotjs)

API REST para la gestión comercial multisucursal desarrollada con Spring Boot. Permite administrar productos, inventario, compras, ventas, transferencias entre sucursales y más, con autenticación JWT y control de roles.

---

## 📋 Tabla de Contenidos

- Tecnologías
- Estructura del Proyecto
- Requisitos Previos
- Configuración
- Ejecución
- Documentación API
- Autenticación
- Endpoints
- Roles y Permisos
- Frontend
- Autor

---

## 🛠 Tecnologías

| Tecnología | Versión | Uso |
|---|---|---|
| Java | 17 | Lenguaje principal |
| Spring Boot | 3.x | Framework principal |
| Spring Security | 6.x | Seguridad y autenticación |
| Spring Data JPA | 3.x | Acceso a datos |
| SQL Server | 2019 | Base de datos |
| JWT (jjwt) | 0.12.x | Tokens de autenticación |
| Swagger / OpenAPI | 3.x | Documentación de la API |
| BCrypt | — | Encriptación de contraseñas |

---

## 📁 Estructura del Proyecto

```
src/
└── main/
    └── java/
        └── com/example/gestion/
            ├── config/               # Configuraciones (CORS, Security, OpenAPI)
            │   ├── CorsConfig.java
            │   ├── OpenApiConfig.java
            │   ├── SecurityBeans.java
            │   └── SecurityConfig.java
            ├── controller/           # Controladores REST
            │   ├── AuthController.java
            │   ├── ProductoController.java
            │   ├── VentaController.java
            │   ├── CompraController.java
            │   ├── TransferenciaController.java
            │   ├── ReporteController.java
            │   └── ...
            ├── dto/                  # Objetos de transferencia de datos
            │   ├── LoginRequest.java
            │   ├── LoginResponse.java
            │   └── ...
            ├── entity/               # Entidades JPA
            │   ├── Producto.java
            │   ├── Venta.java
            │   ├── Compra.java
            │   ├── Transferencia.java
            │   └── ...
            ├── exception/            # Manejo global de excepciones
            │   └── GlobalExceptionHandler.java
            ├── repository/           # Repositorios JPA
            │   └── ...
            ├── security/             # Filtro JWT
            │   └── JwtAuthenticationFilter.java
            ├── service/              # Lógica de negocio
            │   ├── JwtService.java
            │   ├── AuthService.java
            │   ├── VentaService.java
            │   ├── CompraService.java
            │   ├── TransferenciaService.java
            │   ├── ReporteService.java
            │   └── ...
            └── GestionComercialApplication.java
```

---

## ✅ Requisitos Previos

- Java 17 o superior
- Maven 3.8+
- SQL Server 2019 (o SQL Server Express)
- SQL Server Management Studio (SSMS) — para ejecutar el script de BD

---

## ⚙️ Configuración

### 1. Base de Datos

Abre SQL Server Management Studio y ejecuta el script:

```
BDGESTION.sql
```

Esto creará la base de datos `Gestion` con todas las tablas, constraints, datos iniciales y usuarios del sistema.

### 2. application.properties

Edita el archivo `src/main/resources/application.properties` con tus datos:

```properties
# Base de datos
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=Gestion;encrypt=true;trustServerCertificate=true
spring.datasource.username=sa
spring.datasource.password=TU_PASSWORD

# JPA
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.SQLServerDialect

# Swagger
springdoc.swagger-ui.path=/swagger-ui.html

# JWT
jwt.secret=GestionComercialByteWorks2026ClaveJWTSuperSeguraParaHMACSHA384Algorithm
jwt.expiration-ms=3600000

# Servidor
server.port=8080
```

---

## ▶️ Ejecución

### Desde Spring Tool Suite / Eclipse
1. Importa el proyecto como **Maven Project**
2. Espera a que Maven descargue las dependencias
3. Ejecuta `GestionComercialApplication.java` como **Spring Boot App**

### Desde la terminal
```bash
mvn spring-boot:run
```

La API estará disponible en:
```
http://localhost:8080
```

---

## 📖 Documentación API

La documentación interactiva está disponible en Swagger UI:

```
http://localhost:8080/swagger-ui.html
```

---

## 🔐 Autenticación

La API usa **JWT (JSON Web Token)**. Para acceder a los endpoints protegidos:

### 1. Obtener el token

**POST** `/api/auth/login`

```json
{
  "username": "admin",
  "password": "admin123"
}
```

Respuesta:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### 2. Usar el token

En cada petición, agrega el header:

```
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

En **Swagger UI**: haz clic en el botón **Authorize 🔒** y pega el token.

### 3. Usuarios por defecto

| Usuario | Contraseña | Rol |
|---|---|---|
| admin | admin123 | ADMINISTRADOR |
| mventas | ventas123 | VENDEDOR |
| lalmacen | almacen123 | ALMACENERO |

---

## 🌐 Endpoints

### Autenticación
| Método | Endpoint | Descripción | Acceso |
|---|---|---|---|
| POST | `/api/auth/login` | Iniciar sesión y obtener JWT | Público |

### Productos
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/productos` | Listar productos activos |
| GET | `/api/productos/todos` | Listar todos (activos e inactivos) |
| GET | `/api/productos/{id}` | Obtener producto por ID |
| GET | `/api/productos/codigo/{codigo}` | Buscar por código |
| POST | `/api/productos` | Crear producto |
| PUT | `/api/productos/{id}` | Actualizar producto |
| DELETE | `/api/productos/{id}` | Desactivar producto (eliminación lógica) |

### Categorías
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/categorias` | Listar categorías |
| GET | `/api/categorias/{id}` | Obtener por ID |
| POST | `/api/categorias` | Crear categoría |
| PUT | `/api/categorias/{id}` | Actualizar categoría |
| DELETE | `/api/categorias/{id}` | Desactivar (eliminación lógica) |

### Marcas
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/marcas` | Listar marcas |
| GET | `/api/marcas/{id}` | Obtener por ID |
| POST | `/api/marcas` | Crear marca |
| PUT | `/api/marcas/{id}` | Actualizar marca |
| DELETE | `/api/marcas/{id}` | Desactivar (eliminación lógica) |

### Inventario
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/inventario` | Listar todo el inventario |
| GET | `/api/inventario/{id}` | Obtener por ID |
| GET | `/api/inventario/sucursal/{id}` | Inventario por sucursal |
| GET | `/api/inventario/producto/{id}` | Inventario por producto |
| GET | `/api/inventario/buscar?idSucursal=&idProducto=` | Buscar por sucursal y producto |
| POST | `/api/inventario` | Registrar inventario |
| PUT | `/api/inventario/{id}` | Actualizar inventario |

### Ventas
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/ventas` | Listar ventas |
| GET | `/api/ventas/{id}` | Obtener por ID |
| GET | `/api/ventas/numero/{numero}` | Buscar por número |
| GET | `/api/ventas/cliente/{id}` | Ventas por cliente |
| GET | `/api/ventas/sucursal/{id}` | Ventas por sucursal |
| POST | `/api/ventas` | Registrar venta (estado: REGISTRADA) |
| PATCH | `/api/ventas/{id}/estado?estado=X` | Cambiar estado de venta |

**Flujo de estados de Ventas:**
```
REGISTRADA → PAGADA   (descuenta stock_actual, libera stock_reservado)
REGISTRADA → ANULADA  (libera stock_reservado)
PAGADA     → ANULADA  (devuelve stock_actual)
```

### Detalle de Ventas
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/detalle-ventas/venta/{id}` | Detalle por venta |
| POST | `/api/detalle-ventas` | Agregar detalle (reserva stock) |

### Compras
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/compras` | Listar compras |
| GET | `/api/compras/{id}` | Obtener por ID |
| GET | `/api/compras/numero/{numero}` | Buscar por número |
| GET | `/api/compras/proveedor/{id}` | Compras por proveedor |
| GET | `/api/compras/sucursal/{id}` | Compras por sucursal |
| POST | `/api/compras` | Registrar compra (estado: REGISTRADA) |
| PATCH | `/api/compras/{id}/estado?estado=X` | Cambiar estado de compra |

**Flujo de estados de Compras:**
```
REGISTRADA → RECIBIDA (sube stock_actual)
REGISTRADA → ANULADA  (sin cambio de stock)
```

### Detalle de Compras
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/detalle-compras/compra/{id}` | Detalle por compra |
| POST | `/api/detalle-compras` | Agregar detalle |

### Transferencias
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/transferencias` | Listar transferencias |
| GET | `/api/transferencias/{id}` | Obtener por ID |
| GET | `/api/transferencias/numero/{numero}` | Buscar por número |
| GET | `/api/transferencias/origen/{id}` | Por sucursal origen |
| GET | `/api/transferencias/destino/{id}` | Por sucursal destino |
| POST | `/api/transferencias` | Registrar transferencia (estado: PENDIENTE) |
| PATCH | `/api/transferencias/{id}/estado?estado=X` | Cambiar estado |

**Flujo de estados de Transferencias:**
```
PENDIENTE → ENVIADA   (descuenta stock en sucursal origen)
ENVIADA   → RECIBIDA  (sube stock en sucursal destino)
ENVIADA   → ANULADA   (devuelve stock a sucursal origen)
PENDIENTE → ANULADA   (sin cambio de stock)
```

### Detalle de Transferencias
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/detalle-transferencias/transferencia/{id}` | Detalle por transferencia |
| POST | `/api/detalle-transferencias` | Agregar detalle |

### Clientes
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/clientes` | Listar clientes |
| GET | `/api/clientes/{id}` | Obtener por ID |
| GET | `/api/clientes/documento/{numero}` | Buscar por documento |
| GET | `/api/clientes/buscar?nombres=` | Buscar por nombre |
| POST | `/api/clientes` | Crear cliente |
| PUT | `/api/clientes/{id}` | Actualizar cliente |
| DELETE | `/api/clientes/{id}` | Desactivar (eliminación lógica) |

### Proveedores
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/proveedores` | Listar proveedores |
| GET | `/api/proveedores/{id}` | Obtener por ID |
| GET | `/api/proveedores/ruc/{ruc}` | Buscar por RUC |
| POST | `/api/proveedores` | Crear proveedor |
| PUT | `/api/proveedores/{id}` | Actualizar proveedor |
| DELETE | `/api/proveedores/{id}` | Desactivar (eliminación lógica) |

### Sucursales
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/sucursales` | Listar sucursales |
| GET | `/api/sucursales/{id}` | Obtener por ID |
| POST | `/api/sucursales` | Crear sucursal |
| PUT | `/api/sucursales/{id}` | Actualizar sucursal |
| DELETE | `/api/sucursales/{id}` | Desactivar (eliminación lógica) |

### Reportes
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/reportes/stock-bajo` | Productos con stock bajo |
| GET | `/api/reportes/productos-mas-vendidos` | Ranking de productos vendidos |
| GET | `/api/reportes/dashboard` | Resumen general del sistema |
| GET | `/api/reportes/ventas-por-mes` | Ventas agrupadas por mes y año |
| GET | `/api/reportes/compras-por-mes` | Compras agrupadas por mes y año |

---

## 👥 Roles y Permisos

| Endpoint | ADMINISTRADOR | VENDEDOR | ALMACENERO |
|---|:---:|:---:|:---:|
| `/api/reportes/**` | ✅ | ❌ | ❌ |
| `/api/usuarios/**` | ✅ | ❌ | ❌ |
| `/api/compras/**` | ✅ | ❌ | ✅ |
| `/api/inventario/**` | ✅ | ❌ | ✅ |
| `/api/transferencias/**` | ✅ | ❌ | ✅ |
| `/api/ventas/**` | ✅ | ✅ | ❌ |
| `/api/clientes/**` | ✅ | ✅ | ❌ |
| `/api/productos/**` | ✅ | ✅ | ✅ |
| `/api/categorias/**` | ✅ | ✅ | ✅ |
| `/api/marcas/**` | ✅ | ✅ | ✅ |
| `/api/proveedores/**` | ✅ | ✅ | ✅ |
| `/api/sucursales/**` | ✅ | ✅ | ✅ |

---

## 🖥️ Frontend

El frontend está desarrollado en **Angular** y disponible en el repositorio:

🔗 [gestion-comercial-frontend](https://github.com/byteworks7/gestion-comercial-frontend)

### Tecnologías del Frontend

| Tecnología | Uso |
|---|---|
| Angular 17+ | Framework principal |
| TypeScript | Lenguaje principal |
| Bootstrap | Estilos base |
| SweetAlert2 | Alertas y confirmaciones |
| Chart.js | Gráficos del dashboard |
| jsPDF + jspdf-autotable | Exportar reportes a PDF |
| SheetJS (xlsx) | Exportar reportes a Excel |

### Funcionalidades del Frontend

- 🔐 **Login** con JWT y sesión en `sessionStorage`
- 🧭 **Menú dinámico** según rol del usuario
- 📦 **CRUD completo** para todos los módulos
- 🔍 **Búsqueda en tiempo real** en todas las tablas
- ⚠️ **Validación de duplicados** con opción de reactivar inactivos
- 📊 **Dashboard** con gráficos de ventas vs compras y productos más vendidos
- 📄 **Exportar** reportes a PDF y Excel
- ✅ **Verificación de stock** en tiempo real al registrar ventas
- 🔄 **Flujo de estados** visual para ventas, compras y transferencias
- 🎨 **Diseño moderno** con paleta de colores azul corporativo

---

## 👤 Autor

**Bryan Martin Moreno Soto**
Técnico egresado en Desarrollo de Software,
Especialización en desarrollo de sistemas y bases de datos.

📧 byteworks95@gmail.com

🔗 [github.com/byteworks7](https://github.com/byteworks7)

---

## ✅ Funcionalidades Implementadas

- [x] API REST completa con Spring Boot
- [x] Autenticación JWT con roles
- [x] Control de inventario multisucursal
- [x] Flujos de estados: Ventas, Compras y Transferencias
- [x] Stock reservado y disponible
- [x] Eliminación lógica en todas las entidades
- [x] Interfaz web con Angular
- [x] Dashboard con reportes dinámicos y gráficos
- [x] Búsqueda en tiempo real en todas las tablas
- [x] Exportación de reportes a PDF y Excel
- [x] Validación de duplicados con reactivación
- [x] Menú dinámico por roles
- [x] Diseño moderno con paleta corporativa