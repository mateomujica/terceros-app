# Terceros App — Sistema de Gestión de Pagos a Proveedores

Proyecto desarrollado para la materia **Programación 3 (UTN)**. Es un sistema web para la administración de pagos a proveedores (terceros) por parte de una facultad.

## 🧩 Descripción

La aplicación permite gestionar el ciclo completo de relación con proveedores: alta de proveedores, registro de facturas (con sus ítems asociados) y registro de pagos vinculados a cada proveedor.

## 🛠️ Tecnologías utilizadas

- **Java**
- **Spring Boot** (backend / lógica de negocio)
- **Vaadin Flow** (interfaz de usuario, frontend en Java)
- **PostgreSQL** (base de datos relacional)
- **Maven** (gestión de dependencias y build)

## ⚙️ Funcionalidades principales

- Crear y actualizar datos de la Facultad
- CRUD completo de Proveedores (Terceros)
- CRUD de Facturas, cada una compuesta por uno o más Ítems, vinculada a un proveedor
- CRUD de Pagos, registrados sobre un proveedor específico

## 🚀 Cómo ejecutar el proyecto

### Requisitos previos
- Java JDK 17+
- Maven (o usar el wrapper incluido `mvnw`)
- PostgreSQL instalado y corriendo localmente

### Pasos

```bash
# Clonar el repositorio
git clone https://github.com/tu-usuario/terceros-app.git
cd terceros-app

# Restaurar la base de datos (estructura + datos)
# (ajustar según el dump/script de restauración que hayas usado)

# Compilar el proyecto
./mvnw clean install

# Ejecutar la aplicación
./mvnw spring-boot:run
```

### Configuración de base de datos

Configurar la conexión a PostgreSQL en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/terceros_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password
```

**No subir credenciales reales al repositorio.**

## 📚 Contexto académico

Trabajo práctico final de la cátedra Programación 3 (UTN), cuyo objetivo es demostrar el desarrollo de una aplicación web completa: interfaz de usuario, lógica de negocio y diseño de base de datos, utilizando exclusivamente Vaadin Flow, Spring Boot y PostgreSQL.

## 👤 Autor

Mateo Mujica
Estudiante de [TUP] — UTN
