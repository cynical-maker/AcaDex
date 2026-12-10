# Acadex — Plataforma web de gestión académica

Proyecto formativo SENA ADSO · Ficha 3230489 · Instructor: Juan Carlos Ceballos Mendoza

Acadex centraliza tres pilares en una plataforma web ágil (principio de fricción cero):
**asistencia** (Acadex-Check), **calificaciones por evidencias** con alertas de riesgo, y
**foros** por materia/grupo (Acadex-Debate), para Administrador, Instructor y Estudiante.

## Stack (decisión E4a)
- **Backend**: Java 21 + Spring Boot 4 + Spring Data JPA + Spring Security (sesión por roles) + Flyway
- **Frontend**: Thymeleaf + HTML/CSS (guía de estilos del dossier) — ver nota de desviación abajo
- **BD**: PostgreSQL 16 (9 tablas, migraciones `V1__esquema.sql` + `V2__datos.sql`)

> **Desviaciones documentadas respecto a los diagramas/docs iniciales:**
> 1. Los docs de planeación decían React + JWT; la guía oficial E4a (ACTFINAL2026) prescribe Thymeleaf + sesión Spring Security (patrón SoporteYa). Se sigue la guía E4a; JWT/React quedan como mejora E4b si el equipo lo decide.
> 2. **Numeración única de RF**: se adopta la numeración de GitHub issues #1–#25 (la de las Historias de Usuario). `ACADEX_03_Requisitos` usa otra numeración (RF-01..30) — **corregir ese documento** para que coincida.
> 3. Parámetros definidos: **nota mínima aprobatoria 3.0** (escala 0.0–5.0) y **pesos iguales** entre Desempeño/Conocimiento/Producto.

## Módulos y responsables (MoSCoW E4a)
| Módulo | Dueño sugerido | Issues | Tablas |
|---|---|---|---|
| Común / proyecto base | Michael Morales (líder del proyecto y backend, GitHub: cynical-maker) | — | — |
| Seguridad y acceso | Michael Morales | #1–#4 | usuarios |
| Administración | Michael Morales / Erick Cantillo | #5–#12 | usuarios, asignaturas, grupos, carga_academica, matricula_estudiante |
| Asistencia (Acadex-Check) | Stiven Conrado | #13–#15 | asistencia, matricula, carga |
| Calificaciones e indicadores | Michael Morales | #16–#20 | calificacion |
| Boletín digital | Stiven Conrado | #21 | calificacion, asistencia |
| Foros (Acadex-Debate) | Aris Guerrero | #22–#25 | foro, comentario_foro |
| Diseño / diagramas / prototipo | Aris Guerrero | — | docs/diagramas |

## Cómo ejecutar
```bash
cp .env.example .env   # cambia las claves
docker compose up --build
# http://localhost:8080
```
Sin Docker (PostgreSQL local):
```bash
./mvnw spring-boot:run
```

**Usuarios de prueba** (clave `acadex123` — *cambiar al desplegar*):
`admin@acadex.edu.co` (ADMIN) · `instructor@acadex.edu.co` (INSTRUCTOR) · `estudiante@acadex.edu.co` (ESTUDIANTE)

## Verificación
- `./mvnw test` → 7 tests (reglas de promedio/riesgos + contextLoads con H2).
- Ver `docs/VERIFICACION_E4a.md`: checklist RF por RF con su evidencia.

## Estructura
```
src/main/java/.../acadex/
  modelo/        entidades JPA (atributos privados) y enums
  repositorio/   Spring Data
  servicio/      reglas de negocio (UsuarioService, AsistenciaService, CalificacionService)
  controlador/   web (Admin, Instructor, Estudiante, Foro, Auth)
  config/        seguridad por roles, UserDetailsService, menú por rol
src/main/resources/
  db/migration/  V1__esquema.sql, V2__datos.sql (Flyway)
  templates/     vistas Thymeleaf por módulo + fragmentos.html
docs/diagramas/  fuentes PlantUML (.puml) + PNG corregidos y originales E2
```

## Reglas de negocio implementadas
- RN-01 Un único rol por usuario (ADMIN/INSTRUCTOR/ESTUDIANTE)
- RN-02 Usuario inactivo no inicia sesión; nunca se borra (inactivar/reactivar)
- RN-03 Instructor solo gestiona sus cargas asignadas
- RN-04 Estudiante solo ve su boletín y foros de sus grupos matriculados
- RN-05/RN-06 Tres evidencias, promedio = media de las registradas (pesos iguales)
- RN-07 % inasistencia = FALLA / total de clases × 100
- RN-08 Riesgo: promedio < 3.0 (rojo) o % fallas > 15% (ámbar)
- RN-09/RN-10 Foro por materia+grupo, con cierre y fecha límite
- RN-12 Matrícula única estudiante+grupo
