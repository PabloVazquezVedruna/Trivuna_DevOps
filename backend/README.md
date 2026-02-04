# Trivuna REST API 🎮

API REST para una aplicación de Trivia desarrollada con **Spring Boot 3**, siguiendo los principios de **Arquitectura Hexagonal** y el patrón **CQRS** (Command Query Responsibility Segregation).

---

## 🚀 Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.1**
- **Spring Security & JWT** (Autenticación y Autorización)
- **Spring Data JPA** (Persistencia)
- **MySQL** (Base de Datos)
- **Lombok** (Productividad)
- **SpringDoc OpenAPI (Swagger)** (Documentación)
- **Spring Actuator** (Monitorización)
- **Maven Wrapper**

---

## 🏗️ Arquitectura y Patrones

El proyecto está organizado en capas siguiendo la **Arquitectura Hexagonal**:

1.  **Domain**: Contiene las entidades de negocio, excepciones lógicas y puertos (interfaces) de salida.
2.  **Application**: Implementa los casos de uso mediante **CQRS**:
    - **Commands**: Operaciones de escritura (Registro, Crear Preguntas, Responder).
    - **Queries**: Operaciones de lectura (Listar preguntas, obtener usuario).
3.  **Infrastructure**: Adaptadores externos (JPA Repositories, Configuración de Seguridad JWT).
4.  **API**: Controladores REST y DTOs de entrada/salida.

---

## 📁 Estructura del Proyecto

```text
backend/
├── src/main/java/com/trivuna/
│   ├── domain/         # Núcleo del negocio
│   ├── application/    # Lógica de aplicación (Servicios CQRS)
│   ├── infrastructure/ # Persistencia y Seguridad
│   └── api/            # Controladores REST
├── src/main/resources/
│   ├── application.properties # Configuración
│   └── data.sql               # Datos iniciales (Roles, Cursos, Admin)
└── trivuna.sql                # Esquema de base de datos
```

---

## 🛠️ Instalación y Ejecución

### 1. Requisitos Previos

- Java 17 instalado.
- MySQL Server corriendo localmente.

### 2. Base de Datos

Crea la base de datos `trivuna` e importa el esquema:

```bash
mysql -u root -p < trivuna.sql
```

### 3. Ejecución

Navega a la carpeta del backend y usa el Maven Wrapper:

```bash
cd backend
./mvnw spring-boot:run
```

---

## 📖 Documentación de la API (Swagger)

Una vez el servidor esté corriendo en el puerto 8080, puedes acceder a la documentación interactiva:

🔗 **Swagger UI**: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)  
🔗 **API Docs (JSON)**: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

### 🔐 Credenciales de Administrador (Test)

- **Email**: `admin@trivuna.com`
- **Contraseña**: `admin123`

---

## 🧪 Pruebas

Puedes encontrar un archivo `request.http` en `src/test/resources/` con ejemplos listos para probar todos los endpoints (Registro, Login, Preguntas, Respuestas).

---

## 🛠️ Características Especiales

- **Transaccionalidad**: El endpoint de insertar respuesta (`POST /api/answers`) es transaccional. Inserta la respuesta e incrementa el score del usuario y de su curso de forma atómica.
- **Seguridad**: Rutas protegidas por Roles (USER/ADMIN) mediante tokens JWT.
- **Monitorización**: Endpoints de Actuator activos en `/actuator/health`.
