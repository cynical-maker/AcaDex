# Verificación E4a — RF por RF (rama-michael)

Numeración única: **GitHub issues #1–#25** (Historias de Usuario). Parámetros: nota mínima **3.0**, pesos **iguales**.

| RF (issue) | Requisito | Estado | Evidencia / verificación |
|---|---|---|---|
| RF-01 (#1) | Iniciar sesión seguro | ✅ | Login por correo + BCrypt; inactivo rechazado. Probado: 3 roles redirigen a su panel |
| RF-02 (#2) | Rutas frontend por rol | ✅ | SecurityConfig + menú por rol. Probado: ESTUDIANTE → GET /admin = 403 |
| RF-03 (#3) | Endpoints por rol | ✅ | Mismo filtro de seguridad en cada ruta (sesión). ⚠️ Decisión E4a: sesión, no JWT (ver README) |
| RF-04 (#4) | Cerrar sesión segura | ✅ | `/logout` invalida sesión y cookie JSESSIONID |
| RF-05 (#5) | Registrar instructores/estudiantes | ✅ | `/admin/usuarios/nuevo`; correo/documento únicos (UsuarioService) |
| RF-06 (#6) | Actualizar usuarios | ✅ | `/admin/usuarios/{id}` |
| RF-07 (#7) | Inactivar cuentas | ✅ | Inactivar/reactivar; RN-02: nunca se borra |
| RF-08 (#8) | Listado/detalle usuarios | ✅ | `/admin/usuarios` (listado completo) |
| RF-09 (#9) | Asignaturas | ✅ | `/admin/materias`, nombre único |
| RF-10 (#10) | Grupos/fichas | ✅ | `/admin/grupos`, código_ficha único |
| RF-11 (#11) | Vincular estudiantes | ✅ | `/admin/matriculas`; duplicado rechazado (RN-12) |
| RF-12 (#12) | Asignar materias a instructores | ✅ | `/admin/carga-academica` (instructor+materia+grupo) |
| RF-13 (#13) | Asistencia masiva | ✅ | `/instructor/asistencia` POST en una sola operación. Probado end-to-end |
| RF-14 (#14) | % inasistencias | ✅ | AsistenciaService.porcentajeFallas; test unitario |
| RF-15 (#15) | Interfaz ágil (fricción cero) | ✅ | Lista completa del grupo en una pantalla, PRESENTE por defecto |
| RF-16 (#16) | Registrar calificaciones | ✅ | `/instructor/calificaciones`, 3 evidencias 0.0–5.0 validadas |
| RF-17 (#17) | Editar calificaciones | ✅ | Mismo panel recarga y pisa valores (upsert por matrícula+carga) |
| RF-18 (#18) | Promedio en tiempo real | ✅ | CalificacionService.calcularPromedio; test unitario |
| RF-19 (#19) | Alerta nota baja | ✅ | Fila resaltada en panel + etiqueta en Indicadores (< 3.0) |
| RF-20 (#20) | Alerta fallas >15% | ✅ | Indicadores: ámbar, distinto del rojo de nota (RNF-05 paleta) |
| RF-21 (#21) | Boletín digital | ✅ | `/estudiante/boletin` solo sus materias. Probado: refleja notas/fallas al instante |
| RF-22 (#22) | Crear foros | ✅ | `/foros` (solo INSTRUCTOR), título/descripción/fecha límite + carga |
| RF-23 (#23) | Participar en foros | ✅ | Comentar cronológico; solo matriculados ven foros de su grupo |
| RF-24 (#24) | Cerrar foro | ✅ | `cerrado=true`; no acepta comentarios, historial visible |
| RF-25 (#25) | Eliminar comentarios | ✅ | Solo instructor dueño de la carga del foro |

## Base de datos (E4a Parte C)
- `V1__esquema.sql`: 9 tablas del diccionario, orden por dependencias, checks/UK/FK. ✅ Aplicada y validada (`ddl-auto=validate`) en arranque real.
- `V2__datos.sql`: 1 admin, 1 instructor, 2 estudiantes, 2 materias, 2 grupos, 3 cargas, 2 matrículas. ✅

## Pruebas ejecutadas
- `./mvnw test` → **7/7 OK** (6 de reglas de negocio + contextLoads)
- Arranque real con migraciones Flyway aplicadas (H2 modo PostgreSQL): **OK**
- Login de los 3 roles con redirección correcta; estudiante → /admin = **403**; anónimo → /admin = **302 a /login**
- Flujo instructor: asistencia FALLA + notas 2.0/2.5/2.0 → promedio **2.17**, fallas **100%**, alertas visibles; boletín del estudiante actualizado.

## Pendiente / decisiones a confirmar con el instructor
1. Corregir `ACADEX_03_Requisitos` del Drive: su numeración RF-01..30 no coincide con GitHub #1..25.
2. Confirmar nota mínima 3.0, pesos iguales y que E4b use sesión (no JWT) o migrar a JWT.
3. Subir a Drive (carpeta 04_Modelado_UML) los PNG corregidos de `docs/diagramas/` y marcar la propagación en E2 si el instructor lo exige.
