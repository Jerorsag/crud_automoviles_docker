# CRUD de Automóviles - Spring Boot

Sistema CRUD (Create, Read, Update, Delete) para gestión de automóviles desarrollado en Java con Spring Boot. La aplicación funciona exclusivamente por consola, sin interfaz web ni controladores REST.

## 📋 Características

- ✅ CRUD completo de automóviles
- ✅ Interfaz por consola interactiva
- ✅ Conexión a base de datos MySQL
- ✅ Logging profesional con SLF4J y Logback
- ✅ Arquitectura multicapas siguiendo principios SOLID
- ✅ Dockerización completa con Docker Compose
- ✅ Validación de datos y manejo de excepciones

## 🏗️ Estructura del Proyecto

```
crud_automoviles/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/jerorodriguez/crud_automoviles/
│   │   │       ├── entity/              # Entidades JPA
│   │   │       │   └── Automovil.java
│   │   │       ├── repository/          # Repositorios de datos
│   │   │       │   └── AutomovilRepository.java
│   │   │       ├── service/             # Interfaces de servicios
│   │   │       │   └── AutomovilService.java
│   │   │       ├── service/impl/        # Implementaciones de servicios
│   │   │       │   └── AutomovilServiceImpl.java
│   │   │       ├── dto/                 # Data Transfer Objects
│   │   │       │   └── AutomovilDTO.java
│   │   │       ├── exception/           # Excepciones personalizadas
│   │   │       │   ├── AutomovilNotFoundException.java
│   │   │       │   ├── AutomovilAlreadyExistsException.java
│   │   │       │   └── InvalidDataException.java
│   │   │       ├── util/                # Utilidades
│   │   │       │   └── AutomovilMapper.java
│   │   │       ├── config/              # Configuraciones
│   │   │       │   └── DatabaseConfig.java
│   │   │       ├── console/             # Interfaz de consola
│   │   │       │   └── ConsoleApplication.java
│   │   │       └── CrudAutomovilesApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── logback-spring.xml
│   └── test/
├── Dockerfile
├── docker-compose.yml
└── pom.xml
```

## 🎯 Patrones y Principios Aplicados

### Arquitectura por Capas
- **Entity Layer**: Entidades JPA que representan las tablas de la base de datos
- **Repository Layer**: Abstracción de acceso a datos (Repository Pattern)
- **Service Layer**: Lógica de negocio (Service Pattern)
- **DTO Layer**: Objetos de transferencia de datos para desacoplar capas
- **Console Layer**: Interfaz de usuario por consola

### Principios SOLID
- **Single Responsibility**: Cada clase tiene una única responsabilidad
- **Open/Closed**: Extensible mediante interfaces sin modificar código existente
- **Liskov Substitution**: Las implementaciones pueden sustituirse por sus interfaces
- **Interface Segregation**: Interfaces específicas y cohesivas
- **Dependency Inversion**: Dependencias hacia abstracciones (interfaces)

### Patrones de Diseño
- **Repository Pattern**: Abstracción del acceso a datos
- **Service Pattern**: Encapsulación de lógica de negocio
- **DTO Pattern**: Transferencia de datos entre capas
- **Mapper Pattern**: Conversión entre entidades y DTOs
- **Exception Handling**: Manejo centralizado de excepciones

## 🔄 Flujo del CRUD

### 1. Registrar Automóvil
```
Usuario → ConsoleApplication → AutomovilService → AutomovilRepository → MySQL
```

### 2. Listar Automóviles
```
Usuario → ConsoleApplication → AutomovilService → AutomovilRepository → MySQL
```

### 3. Buscar Automóvil
```
Usuario → ConsoleApplication → AutomovilService → AutomovilRepository → MySQL
```

### 4. Actualizar Automóvil
```
Usuario → ConsoleApplication → AutomovilService → AutomovilRepository → MySQL
```

### 5. Eliminar Automóvil
```
Usuario → ConsoleApplication → AutomovilService → AutomovilRepository → MySQL
```

## 🚀 Ejecución del Proyecto

### Prerrequisitos
- Java 17 o superior
- Maven 3.6+
- Docker y Docker Compose (para ejecución con contenedores)

### Opción 1: Ejecución Local (sin Docker)

1. **Configurar MySQL localmente**
   - Crear base de datos: `crud_automoviles`
   - Usuario: `root`
   - Contraseña: `rootpassword`

2. **Actualizar `application.properties`** si es necesario

3. **Compilar y ejecutar**
   ```bash
   mvn clean package
   java -jar target/crud_automoviles-0.0.1-SNAPSHOT.jar
   ```

### Opción 2: Ejecución con Docker Compose (Recomendado)

#### Construir la imagen de la aplicación
```bash
docker-compose build
```

#### Levantar los contenedores
```bash
docker-compose up -d
```

Esto levantará:
- Contenedor de MySQL en el puerto 3306
- Contenedor de la aplicación Spring Boot
- Red interna para comunicación entre servicios
- Volumen persistente para datos de MySQL

#### Ejecutar el proyecto desde consola dentro del contenedor
```bash
# Ver logs del contenedor
docker-compose logs -f app

# Acceder al contenedor de la aplicación
docker exec -it crud-automoviles-app sh

# Dentro del contenedor, la aplicación ya está ejecutándose
# Para interactuar, usar:
docker exec -it crud-automoviles-app sh
```

#### Detener los contenedores
```bash
docker-compose down
```

#### Detener y eliminar volúmenes (⚠️ Elimina los datos)
```bash
docker-compose down -v
```

## 📝 Operaciones CRUD Disponibles

1. **Registrar automóvil**: Crea un nuevo automóvil en el sistema
2. **Listar automóviles**: Muestra todos los automóviles registrados
3. **Buscar por ID**: Busca un automóvil por su identificador
4. **Buscar por placa**: Busca un automóvil por su número de placa
5. **Actualizar automóvil**: Modifica los datos de un automóvil existente
6. **Eliminar automóvil**: Elimina un automóvil del sistema

## 📊 Logging

El sistema utiliza SLF4J con Logback para logging profesional. Los logs se generan en:

- **Consola**: Salida en tiempo real
- **Archivo**: `logs/crud-automoviles.log` (logs generales)
- **Archivo de errores**: `logs/crud-automoviles-error.log` (solo WARN y ERROR)

### Niveles de Logging
- **INFO**: Operaciones principales del sistema
- **WARN**: Advertencias (datos inválidos, duplicados, etc.)
- **ERROR**: Errores y excepciones
- **DEBUG**: Información detallada (solo en perfil dev)

## 🗄️ Base de Datos

### Esquema de la Tabla `automoviles`

| Campo          | Tipo          | Descripción                    |
|----------------|---------------|--------------------------------|
| id             | BIGINT        | Clave primaria (auto-incremental) |
| marca          | VARCHAR(50)    | Marca del automóvil            |
| modelo         | VARCHAR(50)    | Modelo del automóvil           |
| placa          | VARCHAR(20)    | Número de placa (único)        |
| año            | INT           | Año del automóvil              |
| color          | VARCHAR(30)    | Color del automóvil            |
| fecha_registro | DATETIME      | Fecha de registro (automática) |

## 🔧 Configuración

### Variables de Entorno (Docker)

- `SPRING_DATASOURCE_URL`: URL de conexión a MySQL
- `SPRING_DATASOURCE_USERNAME`: Usuario de MySQL
- `SPRING_DATASOURCE_PASSWORD`: Contraseña de MySQL
- `JAVA_OPTS`: Opciones de JVM (memoria, etc.)

### application.properties

Configuración principal en `src/main/resources/application.properties`:
- Conexión a base de datos MySQL
- Configuración de JPA/Hibernate
- Desactivación del servidor web

## 🐛 Solución de Problemas

### Error de conexión a MySQL
- Verificar que MySQL esté corriendo
- Revisar credenciales en `application.properties` o `docker-compose.yml`
- Verificar que el puerto 3306 esté disponible

### La aplicación no inicia
- Verificar que Java 17 esté instalado
- Revisar logs en `logs/crud-automoviles.log`
- Verificar dependencias con `mvn dependency:tree`

### Problemas con Docker
- Verificar que Docker y Docker Compose estén instalados
- Revisar logs: `docker-compose logs`
- Reconstruir imágenes: `docker-compose build --no-cache`

## 📚 Tecnologías Utilizadas

- **Java 17**: Lenguaje de programación
- **Spring Boot 4.0.0**: Framework de aplicación
- **Spring Data JPA**: Abstracción de acceso a datos
- **MySQL 8.0**: Base de datos relacional
- **SLF4J + Logback**: Sistema de logging
- **Maven**: Gestión de dependencias
- **Docker**: Contenedorización
- **Docker Compose**: Orquestación de contenedores

## 👤 Autor

Desarrollado como proyecto académico para Ingeniería de Software 2.

## 📄 Licencia

Este proyecto es de uso educativo.

