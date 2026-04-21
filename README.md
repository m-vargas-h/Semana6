# Semana 6 — Gamer's Heaven API

API REST desarrollada con **Spring Boot** para la gestión del catálogo de videojuegos de la tienda **Gamer's Heaven**. El proyecto aplica los conceptos de la Semana 6 del curso Backend I: arquitectura en capas, inyección de dependencias y exposición de servicios RESTful.

## Tecnologías

- **Java 21**
- **Spring Boot** (Spring Web, Spring Data JPA, H2 Database)
- **Maven** como gestor de dependencias
- **VSCode** como entorno de desarrollo

## Arquitectura

El proyecto sigue una arquitectura en capas con separación clara de responsabilidades:

- **Model** → representa la entidad `Videojuego` con sus atributos (id, título, precio, plataforma, disponibilidad).
- **Repository** → gestiona el acceso a los datos mediante un `ArrayList` poblado internamente (almacenamiento temporal).
- **Service** → contiene la lógica de negocio. Incluye la interfaz `VideojuegoService` y su implementación `VideojuegoServiceImpl`, anotada con `@Service`.
- **Controller** → expone los endpoints REST mediante `@RestController`, delegando las operaciones al servicio.

La comunicación entre capas se realiza mediante **inyección de dependencias** con la anotación `@Autowired`.

## Estructura del proyecto

```
├── 📁 .github
│   └── 📁 java-upgrade
│       ├── 📁 hooks
│       │   └── 📁 scripts
│       │       ├── 📄 recordToolUse.ps1
│       │       └── 📄 recordToolUse.sh
│       └── ⚙️ .gitignore
├── 📁 .mvn
│   └── 📁 wrapper
│       └── 📄 maven-wrapper.properties
├── 📁 src
│   ├── 📁 main
│   │   ├── 📁 java
│   │   │   └── 📁 com
│   │   │       └── 📁 duoc
│   │   │           └── 📁 Semana6
│   │   │               ├── 📁 controller
│   │   │               │   └── ☕ VideojuegoController.java
│   │   │               ├── 📁 model
│   │   │               │   └── ☕ Videojuego.java
│   │   │               ├── 📁 repository
│   │   │               │   └── ☕ VideojuegoRepository.java
│   │   │               ├── 📁 service
│   │   │               │   ├── ☕ VideojuegoService.java
│   │   │               │   └── ☕ VideojuegoServiceImpl.java
│   │   │               └── ☕ Semana6Application.java
│   │   └── 📁 resources
│   │       ├── 📁 static
│   │       ├── 📁 templates
│   │       └── 📄 application.properties
│   └── 📁 test
│       └── 📁 java
│           └── 📁 com
│               └── 📁 duoc
│                   └── 📁 Semana6
│                       └── ☕ Semana6ApplicationTests.java
├── ⚙️ .gitattributes
├── ⚙️ .gitignore
├── 📝 README.md
├── 📄 mvnw
├── 📄 mvnw.cmd
└── ⚙️ pom.xml
```

## Endpoints disponibles

Todos los endpoints responden en formato JSON y están disponibles bajo el prefijo `/api/videojuegos`.

| Método | URL | Descripción |
|--------|-----|-------------|
| `GET` | `/api/videojuegos` | Retorna el listado completo del catálogo |
| `GET` | `/api/videojuegos/{id}` | Retorna un videojuego por su ID |
| `GET` | `/api/videojuegos/titulo/{titulo}` | Retorna un videojuego por su título |
| `GET` | `/api/videojuegos/plataforma/{plataforma}` | Retorna los videojuegos filtrados por plataforma |

## Ejecución

Desde la raíz del proyecto, ejecutar en la terminal:

```bash
./mvnw spring-boot:run
```

En Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

Una vez iniciado el servidor, la API estará disponible en:

```
http://127.0.0.1:8080/api/videojuegos
```
## Documentación Javadoc

El proyecto incluye comentarios Javadoc en todas las capas de la arquitectura. Para generar la documentación ejecutar:

```powershell
.\mvnw javadoc:javadoc
```

Una vez generada, abrir el archivo `index.html` en el navegador:
target\reports\apidocs\index.html

O directamente desde PowerShell:

```powershell
start target\reports\apidocs\index.html
```

## Datos precargados

El repositorio se inicializa con cinco videojuegos de ejemplo que cubren distintas plataformas y estados de disponibilidad, permitiendo probar todos los endpoints sin necesidad de configuración adicional.
