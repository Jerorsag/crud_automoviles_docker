# CRUD de Automóviles - Spring Boot

Sistema CRUD (Create, Read, Update, Delete) para gestión de automóviles desarrollado en Java con Spring Boot. La aplicación funciona exclusivamente por consola, sin interfaz web ni controladores REST.

## Características

- ✅ CRUD completo de automóviles
- ✅ Interfaz por consola interactiva
- ✅ Conexión a base de datos MySQL
- ✅ Logging profesional con SLF4J y Logback
- ✅ Arquitectura multicapas siguiendo principios SOLID
- ✅ Dockerización completa con Docker Compose
- ✅ Validación de datos y manejo de excepciones

## Estructura del Proyecto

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

## Patrones y Principios Aplicados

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

## Flujo del CRUD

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

## Ejecución del Proyecto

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

## Operaciones CRUD Disponibles

1. **Registrar automóvil**: Crea un nuevo automóvil en el sistema
2. **Listar automóviles**: Muestra todos los automóviles registrados
3. **Buscar por ID**: Busca un automóvil por su identificador
4. **Buscar por placa**: Busca un automóvil por su número de placa
5. **Actualizar automóvil**: Modifica los datos de un automóvil existente
6. **Eliminar automóvil**: Elimina un automóvil del sistema

## Logging

El sistema utiliza SLF4J con Logback para logging profesional. Los logs se generan en:

- **Consola**: Salida en tiempo real
- **Archivo**: `logs/crud-automoviles.log` (logs generales)
- **Archivo de errores**: `logs/crud-automoviles-error.log` (solo WARN y ERROR)

### Niveles de Logging
- **INFO**: Operaciones principales del sistema
- **WARN**: Advertencias (datos inválidos, duplicados, etc.)
- **ERROR**: Errores y excepciones
- **DEBUG**: Información detallada (solo en perfil dev)

## Base de Datos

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

## Configuración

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

## Solución de Problemas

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

## Tecnologías Utilizadas

- **Java 17**: Lenguaje de programación
- **Spring Boot 4.0.0**: Framework de aplicación
- **Spring Data JPA**: Abstracción de acceso a datos
- **MySQL 8.0**: Base de datos relacional
- **SLF4J + Logback**: Sistema de logging
- **Maven**: Gestión de dependencias
- **Docker**: Contenedorización
- **Docker Compose**: Orquestación de contenedores


# Guía de Ejecución - CRUD de Automóviles

Esta guía te llevará paso a paso desde cero hasta registrar tu primer automóvil en el sistema.

---

## PASO 1: Limpieza Inicial (Eliminar Contenedores e Imágenes)

### 1.1 Detener y eliminar contenedores
```powershell
docker-compose down
```

### 1.2 Eliminar contenedores, volúmenes y redes
```powershell
docker-compose down -v
```

### 1.3 Verificar contenedores eliminados
```powershell
docker ps -a
```

### 1.4 Eliminar la imagen de la aplicación (opcional)
```powershell
docker rmi crud_automoviles-app
```

### 1.5 Verificar imágenes (opcional)
```powershell
docker images
```

---

## PASO 2: Construcción de la Imagen de la Aplicación

### 2.1 Construir la imagen de la aplicación
```powershell
docker-compose build
```

**Tiempo estimado:** 2-5 minutos (primera vez)

**Qué hace:**
- Descarga las imágenes base (Maven, Java)
- Descarga las dependencias del proyecto
- Compila el código Java
- Crea la imagen final optimizada

### 2.2 Verificar que la imagen se creó correctamente
```powershell
docker images | findstr crud_automoviles
```

Deberías ver: `crud_automoviles-app   latest`

---

## PASO 3: Levantar los Servicios

### 3.1 Levantar todos los servicios (MySQL, App, Adminer)
```powershell
docker-compose up -d
```

**Qué hace:**
- Crea la red interna `crud-network`
- Crea el volumen `mysql_data` para persistencia
- Levanta el contenedor de MySQL
- Espera a que MySQL esté saludable
- Levanta el contenedor de la aplicación
- Levanta el contenedor de Adminer

### 3.2 Verificar que todos los contenedores están corriendo
```powershell
docker-compose ps
```

Deberías ver 3 contenedores en estado "Up":
- `crud-automoviles-mysql` (healthy)
- `crud-automoviles-app` (Up)
- `crud-automoviles-adminer` (Up)

### 3.3 Ver los logs para verificar que todo está bien
```powershell
docker-compose logs mysql
```

Busca el mensaje: `ready for connections`

---

## PASO 4: Ejecutar la Aplicación de Consola

### 4.1 Ejecutar la aplicación de forma interactiva
```powershell
docker exec -it crud-automoviles-app sh -c "java $JAVA_OPTS -jar app.jar"
```

**Qué esperar:**
- Verás los logs de inicio de Spring Boot
- Verás mensajes de conexión a la base de datos
- Finalmente verás el menú principal

---

## PASO 5: Registrar tu Primer Automóvil

### 5.1 Ver el menú principal
Deberías ver algo como:

```
=== MENÚ PRINCIPAL ===
1. Registrar automóvil
2. Listar todos los automóviles
3. Buscar automóvil por ID
4. Buscar automóvil por placa
5. Actualizar automóvil
6. Eliminar automóvil
0. Salir
=====================

Seleccione una opción:
```

### 5.2 Seleccionar la opción 1 (Registrar automóvil)
Escribe: `1` y presiona Enter

### 5.3 Ingresar los datos del automóvil

El sistema te pedirá los siguientes datos uno por uno:

**Marca:**
```
Ingrese la marca: 
```
Ejemplo: `Toyota` (presiona Enter)

**Modelo:**
```
Ingrese el modelo: 
```
Ejemplo: `Corolla` (presiona Enter)

**Placa:**
```
Ingrese la placa: 
```
Ejemplo: `ABC123` (presiona Enter)

**Año:**
```
Ingrese el año: 
```
Ejemplo: `2020` (presiona Enter)

**Color:**
```
Ingrese el color: 
```
Ejemplo: `Blanco` (presiona Enter)

### 5.4 Confirmación de registro
Si todo salió bien, verás:

```
✓ Automóvil registrado exitosamente:
ID: 1
Marca: Toyota
Modelo: Corolla
Placa: ABC123
Año: 2020
Color: Blanco
```

### 5.5 Continuar o salir
Presiona Enter para volver al menú principal.

---

## PASO 6: Verificar en la Base de Datos (Opcional)

### 6.1 Acceder a Adminer
1. Abre tu navegador
2. Ve a: `http://localhost:8080`

### 6.2 Iniciar sesión en Adminer
- **Sistema:** MySQL
- **Servidor:** `mysql`
- **Usuario:** `root`
- **Contraseña:** `rootpassword`
- **Base de datos:** `crud_automoviles`

### 6.3 Ver la tabla automoviles
1. Haz clic en la base de datos `crud_automoviles`
2. Haz clic en la tabla `automoviles`
3. Verás el automóvil que acabas de registrar

---

## PASO 7: Probar Otras Funciones del CRUD

### 7.1 Listar todos los automóviles
En el menú, selecciona: `2`

### 7.2 Buscar por ID
En el menú, selecciona: `3`
Ingresa el ID (ejemplo: `1`)

### 7.3 Buscar por placa
En el menú, selecciona: `4`
Ingresa la placa (ejemplo: `ABC123`)

### 7.4 Actualizar automóvil
En el menú, selecciona: `5`
Sigue las instrucciones en pantalla

### 7.5 Eliminar automóvil
En el menú, selecciona: `6`
Confirma la eliminación

---

## PASO 8: Detener los Servicios (Cuando Termines)

### 8.1 Detener todos los servicios
```powershell
docker-compose stop
```

### 8.2 Detener y eliminar contenedores (mantiene volúmenes)
```powershell
docker-compose down
```

### 8.3 Detener y eliminar todo (incluyendo volúmenes)
```powershell
docker-compose down -v
```

---

## Ejemplo Completo de Sesión

```
=== MENÚ PRINCIPAL ===
1. Registrar automóvil
2. Listar todos los automóviles
3. Buscar automóvil por ID
4. Buscar automóvil por placa
5. Actualizar automóvil
6. Eliminar automóvil
0. Salir
=====================

Seleccione una opción: 1

=== REGISTRAR AUTOMÓVIL ===
Ingrese la marca: Toyota
Ingrese el modelo: Corolla
Ingrese la placa: ABC123
Ingrese el año: 2020
Ingrese el color: Blanco

✓ Automóvil registrado exitosamente:
ID: 1
Marca: Toyota
Modelo: Corolla
Placa: ABC123
Año: 2020
Color: Blanco

Presione Enter para continuar...
```

---

## Solución de Problemas

### Error: "Ports are not available"
- El puerto 3307 está en uso
- Solución: Cambia el puerto en `docker-compose.yml` o detén el servicio que lo usa

### Error: "Cannot connect to MySQL"
- Espera unos segundos más para que MySQL termine de inicializar
- Verifica con: `docker-compose logs mysql`

### La aplicación no muestra el menú
- Ejecuta manualmente: `docker exec -it crud-automoviles-app sh -c "java $JAVA_OPTS -jar app.jar"`

### Error de compilación
- Verifica que tengas Java 17 instalado localmente (solo para desarrollo)
- Reconstruye sin caché: `docker-compose build --no-cache`

---

## Checklist de Verificación

- [ ] Contenedores eliminados correctamente
- [ ] Imagen construida sin errores
- [ ] Todos los servicios levantados (MySQL, App, Adminer)
- [ ] Aplicación ejecutándose y mostrando el menú
- [ ] Primer automóvil registrado exitosamente
- [ ] Datos visibles en Adminer
- [ ] Logs funcionando correctamente

---