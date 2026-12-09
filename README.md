# API de gimnasios

Autor: Héctor Plaza García · 2º DAW · DWES · Proyecto 1

## Tema
API para gestionar una cadena de gimnasios y sus clases dirigidas. El recurso principal es el gimnasio (`Gym`) y el secundario es la clase dirigida (`GymClass`).
Cada clase pertenece a un gimnasio y guarda su `gymId`; al devolver una clase, la respuesta incluye también el nombre del gimnasio (`gymName`).

## Cómo arrancarla
./mvnw spring-boot:run   (en PowerShell: .\mvnw.cmd spring-boot:run)
La API queda en http://localhost:8080. Los datos de ejemplo se cargan al arrancar.

## Endpoints
| Método | Ruta | Qué hace | Respuestas |
|---|---|---|---|
| GET | /api/v1/gyms | Lista todos los gimnasios | 200 (sin gimnasios: `[]` y 200) |
| GET | /api/v1/gyms/{id} | Un gimnasio | 200 · 404 si no existe |
| POST | /api/v1/gyms | Crea un gimnasio | 201 + Location · 409 si el nombre ya existe |
| PUT | /api/v1/gyms/{id} | Reemplaza todos los datos de un gimnasio | 200 · 404 · 409 si el nombre es de otro gimnasio |
| DELETE | /api/v1/gyms/{id} | Borra un gimnasio | 204 · 404 · 409 si tiene clases |
| GET | /api/v1/gyms/{id}/classes | Las clases de un gimnasio | 200 · 404 si el gimnasio no existe |
| GET | /api/v1/classes?level=BEGINNER&gymId=1 | Lista las clases; los dos filtros son opcionales y se pueden combinar | 200 |
| GET | /api/v1/classes/{id} | Una clase | 200 · 404 |
| POST | /api/v1/classes | Crea una clase en un gimnasio (el `gymId` va en el cuerpo) | 201 + Location · 404 si el gimnasio no existe · 400 si las plazas no están entre 1 y 50 |
| DELETE | /api/v1/classes/{id} | Borra una clase | 204 · 404 |
| PUT | /api/v1/classes/{id} | Reemplaza todos los datos de una clase (ampliación) | 200 · 404 si no existe la clase o el gimnasio · 400 si las plazas no están entre 1 y 50 |
| GET | /api/v1/gyms/{id}/stats | Resumen del gimnasio: nº de clases, clases por nivel y total de plazas (ampliación) | 200 · 404 |
| PATCH | /api/v1/gyms/{id}/capacity | Cambia solo el aforo: `{"capacity": 150}` (ampliación) | 200 · 404 · 400 si el aforo no es mayor que 0 |
| PATCH | /api/v1/gyms/{id}/open24h | Cambia solo si abre 24 horas: `{"open24h": true}` (ampliación) | 200 · 404 |
| PATCH | /api/v1/classes/{id}/spots | Cambia solo las plazas de una clase: `{"spots": 20}` (ampliación) | 200 · 404 · 400 si las plazas no están entre 1 y 50 |

## Reglas de negocio
- 409 cuando se crea o se modifica un gimnasio con un nombre que ya tiene otro gimnasio (sin distinguir mayúsculas y minúsculas).
- 409 cuando se intenta borrar un gimnasio que todavía tiene clases.
- 400 cuando se crea o se modifica una clase con un número de plazas (`spots`) que no está entre 1 y 50 (también en el PATCH de plazas).
- 400 cuando se cambia el aforo de un gimnasio con PATCH a un valor que no es mayor que 0.

## Ampliaciones hechas
- PUT /api/v1/classes/{id}, con sus 404 y su 400.
- Dos filtros opcionales combinados en GET /api/v1/classes: `?level=...&gymId=...`, que funcionan por separado y juntos.
- GET /api/v1/gyms/{id}/stats, calculado con Streams: número de clases, cuántas hay de cada nivel y total de plazas.
- Tres PATCH que cambian un solo campo: el aforo y la apertura 24 h de un gimnasio y las plazas de una clase, con sus 404 y 400.

## Decisiones
He elegido gimnasios porque entreno a diario y es un tema que conozco bien, así que me resultaba fácil pensar qué campos y reglas tenían sentido.
He puesto el límite de plazas entre 1 y 50 porque una clase dirigida con más gente no tiene mucho sentido en una sala normal. El nombre del gimnasio lo compruebo sin distinguir mayúsculas para que no se cuele "gimnasio centro" si ya existe "Gimnasio Centro". Para el resumen de stats he creado un DTO aparte (`GymStatsResponse`) y he usado un `TreeMap` para que los niveles salgan siempre en el mismo orden. El gimnasio 5 de los datos de ejemplo no tiene clases a propósito, para poder probar el borrado con 204.
