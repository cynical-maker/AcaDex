Acadex — Plataforma Web de Gestión Académica

Proyecto formativo SENA ADSO
Ficha: 3230489
Instructor: Juan Carlos Ceballos Mendoza

---

1. Descripción del proyecto

Acadex es una plataforma web de gestión académica diseñada para centralizar y optimizar los procesos educativos mediante una interfaz intuitiva, ágil y de baja fricción.

El sistema integra tres pilares fundamentales:

Módulo| Descripción
Acadex-Check| Gestión y seguimiento de asistencia académica.
Calificaciones| Registro de calificaciones por evidencias y detección de riesgos académicos.
Acadex-Debate| Espacios de discusión mediante foros organizados por asignatura y grupo.

La plataforma contempla tres perfiles principales de usuario:

- Administrador: administra usuarios, asignaturas, grupos y matrículas.
- Instructor: gestiona sus cargas académicas, asistencia, calificaciones y foros.
- Estudiante: consulta su información académica, boletines y participa en los foros habilitados.

Flujo general del sistema

                       ACADEX
                          |
             +------------+------------+
             |            |            |
       ADMINISTRADOR  INSTRUCTOR  ESTUDIANTE
             |            |            |
             v            v            v
          Gestión     Seguimiento   Consulta
          académica   académico     académica
             |            |            |
             +------------+------------+
                          |
                +---------+---------+
                |         |         |
                v         v         v
             Asistencia  Notas     Foros
                |         |         |
                v         v         v
             Check     Riesgos   Debate
                |         |         |
                +---------+---------+
                          |
                          v
                  Base de datos
                    PostgreSQL

---

2. Tecnologías utilizadas

La arquitectura tecnológica sigue las directrices establecidas en la decisión E4a.

Capa| Tecnología| Función
Lenguaje| Java 21| Desarrollo del backend.
Framework| Spring Boot 4| Estructura y ejecución de la aplicación.
Persistencia| Spring Data JPA| Gestión de entidades y consultas.
Seguridad| Spring Security| Autenticación y autorización por roles.
Migraciones| Flyway| Control de versiones del esquema de BD.
Frontend| Thymeleaf| Renderizado de vistas del servidor.
Interfaz| HTML5 / CSS3| Estructura y presentación visual.
Base de datos| PostgreSQL 16| Almacenamiento de información.
Pruebas| JUnit / H2| Verificación de funcionalidades y reglas de negocio.
Contenedores| Docker Compose| Despliegue y ejecución del entorno.

Arquitectura general

+--------------------------------------------------+
|                   USUARIO                        |
|       Administrador / Instructor / Estudiante    |
+------------------------+-------------------------+
                         |
                         v
+--------------------------------------------------+
|                  FRONTEND                        |
|              Thymeleaf + HTML/CSS                |
+------------------------+-------------------------+
                         |
                         v
+--------------------------------------------------+
|                   BACKEND                        |
|                                                  |
|  +-------------+  +-------------+                |
|  | Controlador |->|  Servicios  |                |
|  +-------------+  +------+------+                |
|                         |                        |
|                         v                        |
|                 +---------------+                |
|                 | Repositorios  |                |
|                 +-------+-------+                |
+-------------------------+------------------------+
                          |
                          v
+--------------------------------------------------+
|                 BASE DE DATOS                    |
|                  PostgreSQL 16                   |
|                                                  |
|  Usuarios | Grupos | Matrículas | Asistencia     |
|  Calificaciones | Foros | Comentarios            |
+--------------------------------------------------+

---

3. Módulos y responsables

La distribución del trabajo se establece de acuerdo con la planificación MoSCoW de la entrega E4a.

Módulo| Responsable(s)| Issues
Proyecto base y arquitectura| Michael Morales| —
Seguridad y acceso| Michael Morales| #1–#4
Administración| Michael Morales / Erick Cantillo| #5–#12
Acadex-Check| Stiven Conrado| #13–#15
Calificaciones e indicadores| Michael Morales| #16–#20
Boletín digital| Stiven Conrado| #21
Acadex-Debate| Aris Guerrero| #22–#25
Diseño, diagramas y prototipo| Aris Guerrero| —

Distribución funcional

ACADEX
  |
  +--> Seguridad y autenticación
  |       +--> Inicio de sesión
  |       +--> Control de roles
  |       +--> Gestión de sesiones
  |
  +--> Administración
  |       +--> Usuarios
  |       +--> Asignaturas
  |       +--> Grupos
  |       +--> Cargas académicas
  |       +--> Matrículas
  |
  +--> Acadex-Check
  |       +--> Registro de asistencia
  |       +--> Consulta de asistencia
  |       +--> Indicadores de inasistencia
  |
  +--> Calificaciones
  |       +--> Evidencias
  |       +--> Promedios
  |       +--> Alertas de riesgo
  |
  +--> Boletín digital
  |       +--> Consolidación académica
  |       +--> Consulta de resultados
  |
  +--> Acadex-Debate
          +--> Creación de foros
          +--> Comentarios
          +--> Cierre y fechas límite

---

4. Modelo de datos

La base de datos utiliza PostgreSQL 16 y contempla nueve tablas principales.

Tabla| Responsabilidad
"usuarios"| Información de los usuarios y sus roles.
"asignaturas"| Registro de las asignaturas académicas.
"grupos"| Organización de los grupos formativos.
"carga_academica"| Asignación de instructores a grupos y asignaturas.
"matricula_estudiante"| Relación entre estudiantes y grupos.
"asistencia"| Registro de asistencia a clases.
"calificacion"| Almacenamiento de notas por evidencias.
"foro"| Creación y administración de foros.
"comentario_foro"| Participaciones dentro de los foros.

Relaciones generales

USUARIOS
   |
   +----< CARGA_ACADEMICA >---- ASIGNATURAS
   |              |
   |              +------------ GRUPOS
   |
   +----< MATRICULA_ESTUDIANTE >---- GRUPOS
   |                |
   |                +----< ASISTENCIA
   |                |
   |                +----< CALIFICACION
   |
   +----< FORO >---- ASIGNATURAS
             |
             +---- GRUPOS
             |
             +----< COMENTARIO_FORO

Nota: representación conceptual de las relaciones principales; para las cardinalidades y claves foráneas exactas, consultar los diagramas de la base de datos.

Migraciones

Las migraciones se encuentran en:

src/main/resources/db/migration/
    |
    +--> V1__esquema.sql
    |
    +--> V2__datos.sql

- "V1__esquema.sql": creación de tablas y estructura de la base de datos.
- "V2__datos.sql": inserción de datos iniciales.

---

5. Reglas de negocio

Las siguientes reglas definen el comportamiento funcional de Acadex.

Código| Regla| Descripción
RN-01| Roles| Cada usuario tiene un único rol: ADMIN, INSTRUCTOR o ESTUDIANTE.
RN-02| Usuarios inactivos| Un usuario inactivo no puede iniciar sesión. Los registros no se eliminan físicamente.
RN-03| Cargas académicas| El instructor únicamente gestiona sus cargas asignadas.
RN-04| Acceso del estudiante| El estudiante consulta su boletín y los foros de sus grupos matriculados.
RN-05 / RN-06| Evidencias| Las calificaciones contemplan tres tipos de evidencias con pesos iguales.
RN-07| Inasistencia| El porcentaje se calcula mediante la relación entre fallas y clases registradas.
RN-08| Riesgo académico| Se generan alertas por promedio inferior a 3.0 o inasistencia superior al 15 %.
RN-09 / RN-10| Foros| Los foros pertenecen a una asignatura y un grupo, y pueden tener cierre y fecha límite.
RN-12| Matrículas| No se permite duplicar la matrícula de un estudiante en el mismo grupo.

Parámetros académicos

Parámetro| Valor
Nota mínima aprobatoria| 3.0
Nota mínima de la escala| 0.0
Nota máxima de la escala| 5.0
Número de evidencias| 3
Peso por evidencia| Igual para todas
Límite de inasistencia para alerta| 15 %

Cálculo del promedio

Desempeño + Conocimiento + Producto
                  |
                  v
           Suma de notas
                  |
                  v
             División / 3
                  |
                  v
          Promedio académico

Indicadores de riesgo

Condición| Indicador
Promedio inferior a 3.0| Riesgo académico alto
Inasistencia superior al 15 %| Alerta de inasistencia

Fórmula de inasistencia:

             Fallas registradas
% Inasistencia = ---------------------- x 100
                 Total de clases

---

6. Instalación y ejecución

Requisitos previos

Herramienta| Versión
Java JDK| 21
Maven| Wrapper incluido ("mvnw")
PostgreSQL| 16
Docker| Versión compatible
Docker Compose| Versión compatible

Opción A. Ejecución con Docker

1. Clonar el repositorio

git clone https://github.com/cynical-maker/Acadex.git
cd Acadex

2. Configurar las variables de entorno

cp .env.example .env

Editar el archivo ".env" y establecer las credenciales correspondientes.

3. Construir e iniciar los servicios

docker compose up --build

4. Acceder a la aplicación

http://localhost:8080

Opción B. Ejecución sin Docker

1. Configurar PostgreSQL

Crear la base de datos y configurar las credenciales de conexión.

2. Configurar las variables de entorno

Asegurarse de que las variables de conexión estén definidas correctamente.

3. Ejecutar Spring Boot

./mvnw spring-boot:run

En Windows:

.\mvnw.cmd spring-boot:run

4. Abrir la aplicación

http://localhost:8080

---

7. Usuarios de prueba

Para facilitar la verificación de los diferentes perfiles, se proporcionan las siguientes cuentas de prueba.

Rol| Usuario| Contraseña
Administrador| "admin@acadex.edu.co"| "acadex123"
Instructor| "instructor@acadex.edu.co"| "acadex123"
Estudiante| "estudiante@acadex.edu.co"| "acadex123"

Importante: estas credenciales son exclusivamente para pruebas y deben modificarse antes de cualquier despliegue real.

---

8. Pruebas y verificación

El proyecto incluye pruebas automatizadas para validar las reglas de negocio y el contexto de Spring Boot.

Ejecutar las pruebas

./mvnw test

Cobertura de verificación

Prueba| Objetivo
Promedios| Validar el cálculo de calificaciones.
Riesgos académicos| Comprobar las condiciones de alerta.
Contexto Spring| Verificar la carga de la aplicación.
Base de datos H2| Facilitar pruebas sin depender de PostgreSQL.

Estado documentado: 7 pruebas.

Para consultar el detalle de la verificación funcional, revisar:

docs/VERIFICACION_E4a.md

Este documento contiene el checklist de requisitos funcionales y sus respectivas evidencias.

---

9. Estructura del proyecto

La aplicación sigue una arquitectura por capas para separar las responsabilidades y facilitar el mantenimiento.

acadex/
|
+-- src/
|   |
|   +-- main/
|   |   |
|   |   +-- java/
|   |   |   |
|   |   |   +-- .../acadex/
|   |   |       |
|   |   |       +-- modelo/
|   |   |       |   +-- Entidades JPA
|   |   |       |   +-- Enumeraciones
|   |   |       |
|   |   |       +-- repositorio/
|   |   |       |   +-- Interfaces Spring Data
|   |   |       |
|   |   |       +-- servicio/
|   |   |       |   +-- UsuarioService
|   |   |       |   +-- AsistenciaService
|   |   |       |   +-- CalificacionService
|   |   |       |
|   |   |       +-- controlador/
|   |   |       |   +-- Admin
|   |   |       |   +-- Instructor
|   |   |       |   +-- Estudiante
|   |   |       |   +-- Foro
|   |   |       |   +-- Auth
|   |   |       |
|   |   |       +-- config/
|   |   |           +-- Seguridad
|   |   |           +-- UserDetailsService
|   |   |           +-- Menú por rol
|   |   |
|   |   +-- resources/
|   |       |
|   |       +-- db/
|   |       |   +-- migration/
|   |       |       +-- V1__esquema.sql
|   |       |       +-- V2__datos.sql
|   |       |
|   |       +-- templates/
|   |       |   +-- Vistas Thymeleaf
|   |       |   +-- Fragmentos compartidos
|   |       |
|   |       +-- static/
|   |           +-- CSS
|   |           +-- JavaScript
|   |
|   +-- test/
|       +-- Pruebas automatizadas
|
+-- docs/
|   +-- diagramas/
|   |   +-- Fuentes PlantUML (.puml)
|   |   +-- Diagramas PNG
|   |
|   +-- VERIFICACION_E4a.md
|
+-- .env.example
+-- docker-compose.yml
+-- pom.xml
+-- mvnw
+-- README.md

---

10. Decisiones técnicas y desviaciones documentadas

Durante la consolidación del proyecto se establecieron decisiones para mantener coherencia entre la implementación y la guía oficial E4a.

10.1. Arquitectura frontend y autenticación

Documento inicial| Implementación E4a
React| Thymeleaf
JWT| Sesiones de Spring Security

Se adopta Thymeleaf con autenticación basada en sesiones y autorización por roles, siguiendo la guía oficial E4a (ACTFINAL2026) y el patrón utilizado en SoporteYa.

La migración a React y JWT queda como una posible mejora para E4b, sujeta a decisión del equipo.

10.2. Numeración de requisitos funcionales

Se adopta como referencia la numeración de las GitHub Issues #1–#25, correspondiente a las Historias de Usuario.

El documento "ACADEX_03_Requisitos" conserva una numeración diferente (RF-01 a RF-30), por lo que queda pendiente su actualización para mantener la trazabilidad documental.

10.3. Parámetros académicos

Se establecen los siguientes valores:

- Nota mínima aprobatoria: 3.0.
- Escala de calificación: 0.0 a 5.0.
- Evidencias: Desempeño, Conocimiento y Producto.
- Ponderación: pesos iguales entre las tres evidencias.

---

11. Documentación complementaria

Los documentos de apoyo y diseño se encuentran organizados en la carpeta "docs/".

Documento / Carpeta| Contenido
"docs/diagramas/"| Diagramas UML y fuentes PlantUML.
"docs/VERIFICACION_E4a.md"| Evidencias y checklist de requisitos funcionales.
"ACADEX_03_Requisitos"| Especificación de requisitos funcionales.
"README.md"| Documentación principal del proyecto.

---

12. Equipo de desarrollo

Acadex es desarrollado por un equipo de aprendices del programa Análisis y Desarrollo de Software (ADSO) del SENA, pertenecientes a la ficha 3230489.

Integrantes

Integrante| Rol| Responsabilidades
Michael Morales| Líder del proyecto / Backend| Coordinación, arquitectura, seguridad, autenticación y calificaciones.
Erick Cantillo| Desarrollador| Administración y gestión de recursos académicos.
Stiven Conrado| Desarrollador| Módulo de asistencia (Acadex-Check) y boletín digital.
Aris Guerrero| Desarrollador / Diseñador| Módulo de foros (Acadex-Debate), diagramas y prototipo.

Organización del equipo

                 EQUIPO ACADEX
                      |
                      v
              MICHAEL MORALES
              Líder del proyecto
                      |
          +-----------+-----------+
          |           |           |
          v           v           v
        ERICK       STIVEN       ARIS
          |           |           |
          v           v           v
     Administración Asistencia   Foros
                     Boletín      Diseño

Información académica

Campo| Información
Institución| Servicio Nacional de Aprendizaje (SENA)
Programa| Análisis y Desarrollo de Software (ADSO)
Número de ficha| 3230489
Instructor| Juan Carlos Ceballos Mendoza
Proyecto| Acadex — Plataforma Web de Gestión Académica

---

13. Licencia y propósito

Acadex es un proyecto de carácter formativo desarrollado en el marco del programa de formación ADSO del SENA.

Su propósito es aplicar conocimientos de ingeniería de software, desarrollo web, modelado de bases de datos, arquitectura por capas y gestión de proyectos mediante el desarrollo de una solución académica funcional.

---

<p align="center">
  <strong>ACADEX</strong><br>
  Plataforma Web de Gestión Académica<br>
  <sub>Proyecto formativo SENA · ADSO · Ficha 3230489</sub>
</p>
