# Propuesta de proyecto — VetCare API

**Fase 1 (aprobada por el docente).** Estudiante: Alejandro Escobar Barrios (20251020094), Universidad Distrital Francisco José de Caldas.

| Campo | Respuesta |
|---|---|
| Nombre del estudiante | Alejandro Escobar Barrios (20251020094) |
| Nombre del proyecto | VetCare API: gestión de dueños, mascotas y citas de una clínica veterinaria |
| Problema que resuelve | Una clínica veterinaria pequeña lleva clientes, mascotas y citas en papel u hojas sueltas: se duplican citas, el historial queda disperso y es difícil saber qué citas están pendientes. La API centraliza esos datos, los valida y los expone por HTTP/JSON a un cliente Java de consola. |
| Modelo 1 y atributos | **Dueno** (tabla `dueno`): `nombre` (2–100), `telefono` (7–15), `correo` (5–120), `direccion` (5–150) |
| Modelo 2 y atributos | **Mascota** (tabla `mascota`): `nombre` (1–60), `especie` (2–40), `edad` (0–40 años), `peso` (0–200 kg), `dueno_id` (FK) |
| Modelo 3 y atributos | **Cita** (tabla `cita`): `fecha` (AAAA-MM-DD), `motivo` (3–200), `estado` (`pendiente`/`atendida`/`cancelada`, por defecto `pendiente`), `costo` (≥ 0), `mascota_id` (FK) |
| Relaciones entre modelos | **Dueno 1:N Mascota** (`mascota.dueno_id`) y **Mascota 1:N Cita** (`cita.mascota_id`) |
| Endpoint adicional de relación | `GET /duenos/{id}/mascotas` — lista las mascotas de un dueño (200; 404 si el dueño no existe) |
| Endpoint adicional con filtro | `GET /citas?estado=pendiente` — lista solo las citas en ese estado (200; 422 si el estado es inválido) |
