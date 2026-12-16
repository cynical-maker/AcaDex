# Acadex — Plataforma web de gestión académica

<div align="center">

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)
![Flyway](https://img.shields.io/badge/Flyway-CC0200?style=for-the-badge&logo=flyway&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)

</div>
## Enlace de documentación
- **Drive**: https://drive.google.com/drive/folders/1bUutuZ4B855a8OIUcDlvb-nKjTdsgGmT?usp=drive_link


Proyecto formativo SENA ADSO · Ficha 3230489 · Instructor: Juan Carlos Ceballos Mendoza

Acadex centraliza tres pilares en una plataforma web ágil (principio de fricción cero):
**asistencia** (Acadex-Check), **calificaciones por evidencias** con alertas de riesgo, y
**foros** por materia/grupo (Acadex-Debate), para Administrador, Instructor y Estudiante.

<p align="center">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/java/java-original.svg" width="48" title="Java 21">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/spring/spring-original.svg" width="48" title="Spring Boot">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/postgresql/postgresql-original.svg" width="48" title="PostgreSQL">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/maven/maven-original.svg" width="48" title="Maven">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/docker/docker-original.svg" width="48" title="Docker">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/html5/html5-original.svg" width="48" title="HTML5">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/css3/css3-original.svg" width="48" title="CSS3">
</p>

## Stack (decisión E4a)
- **Backend**: Java 21 + Spring Boot 4 + Spring Data JPA + Spring Security (sesión por roles) + Flyway
- **Frontend**: Thymeleaf + HTML/CSS (guía de estilos del dossier) — ver nota de desviación abajo
- **BD**: PostgreSQL 16 (9 tablas, migraciones `V1__esquema.sql` + `V2__datos.sql`)

> **Desviaciones documentadas respecto a los diagramas/docs iniciales:**
> 1. Los docs de planeación decían React + JWT; la guía oficial E4a (ACTFINAL2026) prescribe Thymeleaf + sesión Spring Security (patrón SoporteYa). Se sigue la guía E4a; JWT/React quedan como mejora E4b si el equipo lo decide.
> 2. **Numeración única de RF**: se adopta la numeración de GitHub issues #1–#25 (la de las Historias de Usuario). `ACADEX_03_Requisitos` usa otra numeración (RF-01..30) — **corregir ese documento** para que coincida.
> 3. Parámetros definidos: **nota mínima aprobatoria 3.0** (escala 0.0–5.0) y **pesos iguales** entre Desempeño/Conocimiento/Producto.

## Funcionalidades por rol

| Rol | Qué puede hacer |
|---|---|
| Administrador | Registrar, editar e inactivar usuarios; crear asignaturas y grupos/fichas; matricular estudiantes; asignar carga académica a instructores |
| Instructor | Tomar asistencia masiva de sus grupos; registrar y editar notas por evidencia; ver indicadores de riesgo (nota baja y fallas); crear y moderar foros |
| Estudiante | Consultar su boletín digital (evidencias, promedio y % de fallas) y participar en los foros de sus grupos |

## Módulos y responsables (MoSCoW E4a)
| Módulo | Dueño sugerido | Issues | Tablas |
|---|---|---|---|
| Común / proyecto base | Michael Morales (líder del proyecto y backend, GitHub: cynical-maker) | — | — |
| Seguridad y acceso | Michael Morales (@cynical-maker) | #1–#4 | usuarios |
| Administración | Erick Cantillo (@Erickxz6) | #5–#12 | usuarios, asignaturas, grupos, carga_academica, matricula_estudiante |
| Asistencia (Acadex-Check) | Stiven Conrado (@stivenconrado12-prog) | #13–#15 | asistencia, matricula, carga |
| Calificaciones e indicadores | Michael Morales (@cynical-maker) | #16–#20 | calificacion |
| Boletín digital | Stiven Conrado (@stivenconrado12-prog) | #21 | calificacion, asistencia |
| Foros (Acadex-Debate) | Aris Guerrero (@guerrerobossa) | #22–#25 | foro, comentario_foro |
| Diseño / diagramas / prototipo | Aris Guerrero (@guerrerobossa) | — | Drive: 04_Modelado_UML |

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

| Rol | Correo |
|---|---|
| ADMIN | admin@acadex.edu.co |
| INSTRUCTOR | instructor@acadex.edu.co |
| ESTUDIANTE | estudiante@acadex.edu.co |

## Verificación
- `./mvnw test` → 7 tests (reglas de promedio/riesgos + contextLoads con H2).
- La verificación RF por RF se lleva en los issues de GitHub #1 al #25 (hito E4a) y en la carpeta 05_Validación de Drive.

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
```

Los diagramas y demás documentación del proyecto se manejan en las carpetas de Drive del equipo (01 a 06), no en este repositorio.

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



