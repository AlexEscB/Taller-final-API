# VetCare API — Clínica veterinaria

API REST con **FastAPI + SQLite** y **cliente Java de consola (MVC, Maven)** que la consume, para gestionar dueños, mascotas y citas de una clínica veterinaria.

**Autor:** Alejandro Escobar Barrios — 20251020094 — Universidad Distrital Francisco José de Caldas

## Problema que resuelve

Una clínica veterinaria pequeña suele llevar clientes, mascotas y citas en papel u hojas sueltas: se duplican citas, el historial queda disperso y es difícil saber qué citas están pendientes. VetCare centraliza esos datos, los valida y los expone por HTTP/JSON.

## Requisitos

| Herramienta | Versión |
|---|---|
| Python | 3.11 o superior |
| JDK | 17 o superior |
| Maven | 3.9 o superior (incluido vía wrapper `mvnw`, no requiere instalación) |

## Estructura del repositorio

```
vetcare/
├── api/          # API REST (FastAPI + SQLite)
│   ├── app/
│   │   ├── database.py   # Conexión y sesión de SQLite
│   │   ├── main.py       # Punto de entrada (Swagger en /docs)
│   │   ├── models.py     # Dueno, Mascota, Cita (SQLModel)
│   │   └── routers/      # Un APIRouter por recurso
│   └── requirements.txt
├── cliente/      # Cliente Java MVC (Maven + Jackson)
│   ├── pom.xml
│   └── src/main/java/edu/poo/vetcare/
│       ├── Main.java
│       ├── controller/    # VetCareController
│       ├── model/         # Dueno, Mascota, Cita
│       ├── repository/    # ApiClient, CrudRepository, repos concretos
│       └── view/          # ConsolaView
├── docs/         # Diagramas, propuesta y guía de sustentación
└── README.md
```

## Ejecutar la API

Desde la carpeta `api/`:

```bash
python -m venv .venv
# Windows: .venv\Scripts\Activate.ps1   |   Linux/macOS: source .venv/bin/activate
pip install -r requirements.txt
fastapi dev app/main.py
```

La API queda en `http://127.0.0.1:8000` y la documentación Swagger en `http://127.0.0.1:8000/docs`.

## Ejecutar el cliente Java

Con la API encendida, desde la carpeta `cliente/`:

```bash
./mvnw compile exec:java        # Linux/macOS
mvnw.cmd compile exec:java     # Windows
```

La primera ejecución descarga Maven 3.9.9 automáticamente (wrapper).

## Endpoints de la API (16)

| Método | Ruta | Descripción | Éxito | Errores |
|---|---|---|---|---|
| GET | `/duenos` | Listar dueños (paginado) | 200 | 422 |
| GET | `/duenos/{id}` | Consultar un dueño | 200 | 404 |
| GET | `/duenos/{id}/mascotas` | Mascotas de un dueño | 200 | 404 |
| POST | `/duenos` | Crear un dueño | 201 | 422 |
| PUT | `/duenos/{id}` | Reemplazar un dueño | 200 | 404, 422 |
| DELETE | `/duenos/{id}` | Eliminar un dueño sin mascotas | 204 | 404, 409 |
| GET | `/mascotas` | Listar mascotas (paginado) | 200 | 422 |
| GET | `/mascotas/{id}` | Consultar una mascota | 200 | 404 |
| POST | `/mascotas` | Crear una mascota (valida el dueño) | 201 | 404, 422 |
| PUT | `/mascotas/{id}` | Reemplazar una mascota (valida el dueño) | 200 | 404, 422 |
| DELETE | `/mascotas/{id}` | Eliminar una mascota sin citas | 204 | 404, 409 |
| GET | `/citas` | Listar citas; filtro opcional `?estado=` | 200 | 422 |
| GET | `/citas/{id}` | Consultar una cita | 200 | 404 |
| POST | `/citas` | Crear una cita (valida la mascota) | 201 | 404, 422 |
| PUT | `/citas/{id}` | Reemplazar una cita (valida la mascota) | 200 | 404, 422 |
| DELETE | `/citas/{id}` | Eliminar una cita | 204 | 404 |

## Datos de ejemplo (para probar en Swagger)

```json
// POST /duenos
{"nombre": "Laura Gómez", "telefono": "3001234567", "correo": "laura@correo.com", "direccion": "Cra 7 # 45-10"}

// POST /mascotas
{"nombre": "Max", "especie": "Perro", "edad": 4, "peso": 18.5, "dueno_id": 1}

// POST /citas
{"fecha": "2026-12-10", "motivo": "Vacunación anual", "estado": "pendiente", "costo": 45000, "mascota_id": 1}
```

## Notas de implementación

- `GET /citas` valida el filtro `estado` con `Query(pattern=...)`: un valor inválido devuelve 422.
- `DELETE` de un padre con hijos responde 409 con un `detail` claro.
- El `ApiClient` de Java usa **HTTP/1.1 explícito** porque Uvicorn no admite la mejora a HTTP/2 (sin esto, los POST llegan vacíos y fallan con 422).
- SQLModel 0.0.50 no soporta `pattern` en `Field`; para `fecha` y `estado` se usa `Field` de Pydantic, con la misma validación y el mismo resultado.

---

*Proyecto de programación avanzada — Alejandro Escobar Barrios (20251020094).*
