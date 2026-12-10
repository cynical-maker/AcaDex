# Diagramas corregidos (E4a)

Fuentes PlantUML editables (`.puml`) + PNG exportados. Los originales de E2 quedan en `originales/`.

| # | Archivo | Estado |
|---|---|---|
| 01 | `01_diagrama_entidad_relacion` | ✅ 9 tablas, coincide con `V1__esquema.sql` |
| 02 | `02_diagrama_clases_corregido` | 🔧 Corregido: atributos **privados** `-`, métodos públicos `+`; `Asistencia` con enum `EstadoAsistencia` (antes `boolean asistio`); nombres del diccionario (`documento`, `apellido`, `nombreMateria`, `codigoFicha`, `cerrado`); agregadas `CargaAcademica` y `MatriculaEstudiante`; ADMIN/INSTRUCTOR/ESTUDIANTE = `Usuario` + enum `Rol` (RN-01) |
| 03 | `03_diagrama_casos_de_uso` | 🔧 Con numeración RF de GitHub #1–25; sin actor “Sistema” |
| 04 | `04_diagrama_actividades` | ✅ Asistencia + calificaciones con decisiones de riesgo (3.0 / 15%) |
| 05 | `05_diagrama_componentes` | 🔧 Stack real E4a (Thymeleaf + Spring Security por sesión; JWT queda para E4b) |
| 06 | `06_diagrama_despliegue` | 🔧 Stack real: Docker + Spring Boot + PostgreSQL 16 (antes Node/.NET y MySQL genéricos) |
| 07 | `07_diagrama_secuencia_asistencia` | ➕ Nuevo (faltaba en E2): secuencia de asistencia masiva |
| 08 | `08_diagrama_estados` | ➕ Nuevo (faltaba en E2): estados de Foro y de `Usuario.activo` |

## Cómo regenerar los PNG
```bash
plantuml -tpng docs/diagramas/*.puml
```

## Pendientes de diagramas
- Secuencia de calificaciones y de login (opcionales si el instructor los pide aparte).
- Actualizar el documento `03_Requisitos` del Drive con la numeración RF única de GitHub.
