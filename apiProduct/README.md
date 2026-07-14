# apiProduct

API REST de Productos — Java 17 + Spring Boot 3

## Stack

- Java 17
- Spring Boot 3.2.5
- Spring Web
- Spring Data JPA
- H2 Database (en memoria)
- MapStruct 1.5.5
- Hibernate Validator (Jakarta Validation)
- Lombok
- Maven

## Estructura de paquetes

```
com.jhoncardenas.v0
├── facade
│   ├── mapper      -> ProductFacadeMapper (facade.dto <-> business.dto)
│   ├── dto         -> ProductRequestDto (con validaciones), ProductResponseDto
│   └── impl        -> ProductController (endpoints REST)
├── business
│   ├── dto         -> ProductBusinessDto
│   ├── impl        -> ProductServiceImpl
│   └── dao
│       ├── entity     -> ProductEntity
│       ├── mapper     -> ProductEntityMapper (entity <-> business.dto)
│       └── repository -> ProductRepository
└── commons
    └── exception   -> ResourceNotFoundException, ApiError, GlobalExceptionHandler
```

## Cómo ejecutar el proyecto

### Requisitos previos
- JDK 17 instalado (`java -version`)
- Maven instalado (`mvn -version`)

### Pasos

```bash
# 1. Clonar el repositorio
git clone <URL_DE_TU_REPO>
cd apiProduct

# 2. Compilar el proyecto
mvn clean install

# 3. Ejecutar la aplicación
mvn spring-boot:run
```

La aplicación se levanta en `http://localhost:8080`.

### Consola H2 (opcional, para ver los datos)
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:productdb`
- Usuario: `sa`
- Contraseña: (vacío)

## Endpoints

| Método | URL                     | Descripción                |
|--------|-------------------------|-----------------------------|
| POST   | /api/products           | Crear producto              |
| GET    | /api/products           | Listar todos los productos  |
| GET    | /api/products/{id}      | Obtener producto por ID      |
| PUT    | /api/products/{id}      | Actualizar producto          |
| DELETE | /api/products/{id}      | Eliminar producto            |

### Ejemplo de request (POST /api/products)

```json
{
  "nombre": "Laptop Lenovo",
  "descripcion": "Laptop 16GB RAM, 512GB SSD",
  "precio": 3500.00,
  "stock": 10
}
```

### Ejemplo de respuesta de error de validación (400)

```json
{
  "timestamp": "2026-07-13 10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Error de validación en los datos enviados",
  "path": "/api/products",
  "details": [
    "nombre: El nombre es obligatorio",
    "precio: El precio debe ser mayor a 0"
  ]
}
```

## Estrategia de ramas Git

Este proyecto sigue el flujo:

1. `master` → rama estable/principal
2. `develop` → creada a partir de `master`, integra features
3. `feature/*` → una rama por funcionalidad:
   - `feature/create-product`
   - `feature/get-products`
   - `feature/get-product-by-id`
   - `feature/update-product`
   - `feature/delete-product`

### Comandos sugeridos

```bash
# Crear develop desde master
git checkout master
git pull
git checkout -b develop
git push -u origin develop

# Por cada funcionalidad
git checkout develop
git checkout -b feature/create-product
# ... trabajar, commitear ...
git push -u origin feature/create-product
# Abrir Pull Request feature/create-product -> develop y mergear

# Repetir para cada feature/*

# Al finalizar todas las features, consolidar en master
git checkout master
git merge develop
git push
```

## Notas de diseño

- No se realiza mapeo manual en controladores ni servicios: todo el mapeo entre capas
  se hace con MapStruct (`ProductFacadeMapper` y `ProductEntityMapper`).
- Las validaciones (`@NotNull`, `@NotBlank`, `@Size`) están declaradas únicamente en
  `ProductRequestDto` (capa facade.dto), y se activan con `@Valid` en el controlador.
- Los errores se gestionan de forma centralizada con `@RestControllerAdvice`
  (`GlobalExceptionHandler`), devolviendo una estructura `ApiError` consistente.
