# Matrícula Cloud 360 (versión de práctica)
Spring Boot 4.1 · Java 25 · SQL Server 2022 · Docker

## Levantar con Docker
Con Docker Desktop abierto, en esta carpeta y en este orden:

    docker compose -f docker-compose-db.yml up -d
    docker compose -f docker-compose-db.yml logs -f db-init    (espera "Base de datos creada", sal con Ctrl+C)
    docker compose -f docker-compose-be.yml up -d --build

- Swagger: http://localhost:8080/swagger-ui.html
- SSMS: servidor `localhost,1434`, usuario `sa`, clave en `.env`
- Ver errores del backend: `docker compose -f docker-compose-be.yml logs -f`
- Detener: los mismos comandos con `down` (primero be, luego db)
- Si cambias db.sql: `docker compose -f docker-compose-db.yml down -v` y vuelve a levantar (borra los datos)

Para programar en IntelliJ: levanta solo la base y ejecuta `AppApplication`.

## Llevar las imágenes en USB
    docker save -o imagenes.tar edufuturo-api:1.0 mcr.microsoft.com/mssql/server:2022-latest
    docker load -i imagenes.tar

## Maven wrapper
`mvnw`, `mvnw.cmd` y `.mvn/` no vienen incluidos. Con Maven e internet: `mvn wrapper:wrapper`.
O cópialos de un proyecto nuevo de https://start.spring.io
Docker no los necesita.

## Estructura (pe/edu/vallegrande/app)
- `model`: tablas y datos de entrada
- `repository`: consultas
- `service`: interfaces
- `service/impl`: **reglas de negocio**
- `rest`: rutas de la API y manejo de errores
- `resources/sql/db.sql`: tablas, restricciones y datos

## Reglas del caso
| Regla | Dónde |
|---|---|
| No duplicar carrera + periodo (DNI/correo únicos) | MatriculaServiceImpl, EstudianteServiceImpl, índices únicos |
| Cursos con profesor; un profesor dicta varios | tabla curso |
| Promotor y sede obligatorios | MatriculaRequest y columnas NOT NULL |
| Borrado lógico con fecha y hora | campo deleted_at |

## Probar en Postman o Swagger
- Estudiantes: `/api/estudiantes` (GET, POST, PUT /{id}, DELETE /{id}, PATCH /{id}/restaurar)
- Importar: POST `/api/estudiantes/importar` (campo `archivo`, ejemplos en `datos/`)
- Exportar: `/api/estudiantes/exportar/pdf` y `/exportar/excel`
- Matrículas: `/api/matriculas` (mismas operaciones) y `/por-promotor`
- Catálogos: `/api/catalogos/sedes|promotores|profesores|carreras|cursos`

Ejemplo para matricular (enviarlo dos veces debe dar error 409 la segunda):

    {"dni":"70000001","carreraId":2,"codigoPromotor":"PR001","sedeId":1,"periodo":"2026-II"}

En Postman puedes importar todo desde la URL http://localhost:8080/v3/api-docs
