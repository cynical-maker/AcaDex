# Issues actualizados de Acadex (para GitHub)

Estos son los 25 issues ya corregidos, con el mismo numero y titulo base que tienen hoy en GitHub, pero con el texto ajustado a lo que realmente se construyo en la rama-michael.

Que estaba mal en los actuales:

- Los issues #21 a #25 no tenian labels.
- El #3 y el #4 hablaban de token JWT y respuestas 401. Lo que quedo implementado en E4a es sesion de Spring Security, asi que el texto actual no describe la realidad.
- Varios citan RNF que no existen en el documento 03 de Requisitos (por ejemplo RNF-14; ese documento solo llega hasta RNF-12) y mezclan numeraciones de otros papeles del equipo.
- En los insumos faltaba casi siempre la ruta, la pantalla y la clase o servicio donde vive el requisito. Si alguien nuevo entra, no sabe donde mirar.
- El #2 decia que un estudiante es "redireccionado" a No autorizado. En realidad Spring Security responde 403 con la pagina de error. El texto ya lo dice asi.
- Ninguno tenia asignado ni hito. Eso no se arregla con el texto: hay que asignarlos en la interfaz y crear el hito E4a. Al final de este archivo dejo la sugerencia.

Como aplicarlos:

1. Manual, pegando titulo, labels y cuerpo de cada bloque en su issue.
2. Con el script de esta misma carpeta, desde una terminal donde tengas token de GitHub:

```bash
GITHUB_TOKEN=tu_token python3 docs/issues/aplicar_issues.py
```

Sin token el script solo hace una revision en seco y no toca nada.

---

## #1 RF-01 · Iniciar sesión seguro
Labels: seguridad, requisito, M-debe/S

```markdown
## Requisito
RF-01 · Permitir el inicio de sesión con correo y contraseña.

## Historia de usuario
Como usuario registrado, quiero iniciar sesión con mi correo y contraseña, para acceder a las funciones de mi rol.

## Criterios de aceptación
- Dado un usuario activo con credenciales correctas, cuando inicio sesión, entonces entro al panel que corresponde a mi rol (Admin, Instructor o Estudiante).
- Dado un correo o contraseña incorrectos, cuando intento iniciar sesión, entonces el sistema muestra "Usuario o contraseña incorrectos" y no da acceso.
- Dado un usuario inactivo, cuando intenta iniciar sesión, entonces el sistema lo rechaza (RN-02 del documento 03).

## Insumos de diseño
- Tablas: usuarios
- Pantalla: /login
- Clases: AcadexUserDetailsService (busca el usuario por correo), SecurityConfig, RedireccionPorRol
- Diagrama: casos de uso (Iniciar sesión seguro)
- RNF relacionados: RNF-01 (contraseñas con BCrypt), RNF-02 (sesión con expiración)
```

## #2 RF-02 · Restringir rutas del frontend por rol
Labels: seguridad, requisito, M-debe/S

```markdown
## Requisito
RF-02 · Restringir el acceso a las rutas según el rol asignado.

## Historia de usuario
Como sistema, quiero que cada usuario solo vea y pueda abrir las rutas de su rol, para proteger la información de los demás módulos.

## Criterios de aceptación
- Dado un estudiante que abre una ruta de administrador, cuando el servidor revisa su rol, entonces responde 403 con la página "No autorizado".
- Dado un instructor autenticado, cuando ve el menú, entonces no aparece el módulo de Administración.
- Dado un usuario sin sesión que abre una ruta protegida, entonces se le pide iniciar sesión.

## Insumos de diseño
- Pantallas: menú según rol en templates/fragmentos.html, página de error en templates/error.html
- Clases: SecurityConfig (requestMatchers por rol), UsuarioActualAdvice (expone el rol a la vista)
- Diagrama: componentes (SecurityConfig), despliegue
- RNF relacionados: RNF-02
```

## #3 RF-03 · Proteger el acceso por rol en el servidor
Labels: seguridad, requisito, M-debe/S

```markdown
## Requisito
RF-03 · Validar el rol en el servidor en cada ruta protegida, no solo en la pantalla.

## Historia de usuario
Como sistema, quiero validar el rol del usuario en el servidor, para que nadie entre a un módulo escribiendo la URL directamente, aunque no use el menú.

## Criterios de aceptación
- Dada una petición sin sesión a una ruta protegida, cuando llega al servidor, entonces se redirige al login.
- Dada una petición con un rol insuficiente, cuando llega a una ruta restringida, entonces responde 403.

Nota de E4a: en esta fase no hay API pública con token. La protección se hace con la sesión de Spring Security en los controladores (AdminController, InstructorController, EstudianteController, ForoController). El JWT queda como mejora para E4b si el instructor lo pide.

## Insumos de diseño
- Clases: SecurityConfig (filterChain con roles por ruta)
- Diagrama: componentes corregido (docs/diagramas/05)
- RNF relacionados: RNF-02, RNF-03
```

## #4 RF-04 · Cerrar sesión de forma segura
Labels: seguridad, requisito, M-debe/S

```markdown
## Requisito
RF-04 · Cerrar la sesión del usuario de forma segura.

## Historia de usuario
Como usuario, quiero cerrar sesión de forma segura, para proteger mi cuenta al terminar de usar la plataforma.

## Criterios de aceptación
- Dado un usuario con sesión activa, cuando cierra sesión, entonces la sesión se invalida en el servidor y se borra la cookie.
- Dado un usuario que ya cerró sesión, cuando intenta abrir una ruta protegida, entonces se le pide iniciar sesión de nuevo.

## Insumos de diseño
- Pantalla: botón Cerrar sesión del menú (fragmentos.html), ruta POST /logout
- Clases: SecurityConfig (.logout con invalidateHttpSession)
- Tablas: usuarios (no se borra nada, solo termina la sesión)
- RNF relacionados: RNF-02
```

## #5 RF-05 · Registrar instructores y estudiantes
Labels: administracion, requisito, M-debe/S

```markdown
## Requisito
RF-05 · Registrar nuevos usuarios (administrador, instructores y estudiantes) desde el módulo de administración.

## Historia de usuario
Como administrador, quiero registrar nuevos usuarios, para darles acceso a la plataforma.

## Criterios de aceptación
- Dado el formulario con documento, nombre, apellido, correo y rol completos, cuando lo guardo, entonces el usuario queda creado y puede iniciar sesión con la contraseña temporal.
- Dado un correo o documento que ya existe, cuando intento guardar, entonces el sistema muestra el error y no crea el usuario.
- La contraseña se guarda con BCrypt, nunca en texto plano (RNF-01).

## Insumos de diseño
- Tablas: usuarios
- Pantallas: /admin/usuarios, /admin/usuarios/nuevo
- Clases: AdminController, UsuarioService.registrar, entidad Usuario
- RNF relacionados: RNF-01, RNF-03
```

## #6 RF-06 · Actualizar información de usuarios
Labels: administracion, requisito, M-debe/S

```markdown
## Requisito
RF-06 · Actualizar los datos de un usuario existente.

## Historia de usuario
Como administrador, quiero actualizar la información de un usuario, para mantener sus datos al día.

## Criterios de aceptación
- Dado un cambio de nombre, correo, documento o rol, cuando lo guardo, entonces se refleja de inmediato en el listado.
- Dado un correo o documento que ya usa otro usuario, cuando intento guardar, entonces el sistema lo rechaza con un mensaje y vuelve al formulario.

## Insumos de diseño
- Tablas: usuarios
- Pantallas: /admin/usuarios/{id}
- Clases: AdminController.guardarUsuario (rama de edición), UsuarioRepository.findByCorreo / findByDocumento
- RNF relacionados: RNF-03, RNF-08
```

## #7 RF-07 · Inactivar cuentas de usuarios
Labels: administracion, requisito, M-debe/S

```markdown
## Requisito
RF-07 · Inactivar y reactivar cuentas sin eliminarlas.

## Historia de usuario
Como administrador, quiero inactivar una cuenta sin borrarla, para revocar el acceso conservando su historial académico.

## Criterios de aceptación
- Dado un usuario inactivo, cuando intenta iniciar sesión, entonces el sistema lo rechaza.
- Dado un usuario inactivo, su registro sigue en la base y en el listado como Inactivo, así que sus notas y asistencias no se pierden.
- Dado un usuario inactivo, cuando el administrador lo reactiva, entonces vuelve a poder iniciar sesión.

## Insumos de diseño
- Tablas: usuarios (campo activo)
- Pantallas: /admin/usuarios (botones Inactivar / Reactivar)
- Clases: UsuarioService.inactivar / reactivar, AcadexUserDetailsService (deshabilita el login si no está activo)
- RNF relacionados: RNF-08
```

## #8 RF-08 · Consultar listado y detalle de usuarios
Labels: administracion, requisito, M-debe/S

```markdown
## Requisito
RF-08 · Consultar el listado de usuarios con filtro por rol y estado.

## Historia de usuario
Como administrador, quiero consultar los usuarios y filtrarlos, para verificar y gestionar la plataforma.

## Criterios de aceptación
- Dado el listado de usuarios, cuando filtro por rol, entonces veo solo los de ese rol.
- Dado el listado, cuando filtro por estado (activo o inactivo), entonces veo solo los que coinciden.
- Dado un usuario del listado, cuando abro su edición, entonces veo el detalle de sus datos.

## Insumos de diseño
- Tablas: usuarios
- Pantallas: /admin/usuarios (con el formulario de filtro), /admin/usuarios/{id}
- Clases: AdminController.usuarios, UsuarioRepository.findByRol / findByActivo
- RNF relacionados: RNF-08
```

## #9 RF-09 · Crear y configurar asignaturas
Labels: administracion, requisito, M-debe/S

```markdown
## Requisito
RF-09 · Crear y editar asignaturas o materias.

## Historia de usuario
Como administrador, quiero crear y configurar asignaturas, para estructurar la oferta académica.

## Criterios de aceptación
- Dado un nombre de materia único, cuando la creo, entonces queda disponible para asignarse a grupos e instructores.
- Dado un nombre de materia que ya existe, cuando intento crearlo o editar otra materia con ese nombre, entonces el sistema lo rechaza.
- Dada una asignatura existente, cuando la edito, entonces quedan actualizados su nombre y descripción.

## Insumos de diseño
- Tablas: asignaturas
- Pantallas: /admin/materias, /admin/materias/{id}/editar
- Clases: AdminController (materias), entidad Asignatura
- RNF relacionados: RNF-03, RNF-08
```

## #10 RF-10 · Crear y configurar grupos/fichas
Labels: administracion, requisito, M-debe/S

```markdown
## Requisito
RF-10 · Crear y editar grupos o fichas de formación.

## Historia de usuario
Como administrador, quiero crear y configurar grupos o fichas, para organizar a los estudiantes.

## Criterios de aceptación
- Dado un código de ficha único, cuando creo el grupo, entonces queda disponible para matricular estudiantes y asignar cargas.
- Dado un código de ficha que ya existe, cuando intento crearlo o editar otro grupo con ese código, entonces el sistema lo rechaza.
- Dado un grupo existente, cuando lo edito, entonces quedan actualizados su código y su nombre.

## Insumos de diseño
- Tablas: grupos
- Pantallas: /admin/grupos, /admin/grupos/{id}/editar
- Clases: AdminController (grupos), entidad Grupo
- RNF relacionados: RNF-03, RNF-08
```

## #11 RF-11 · Vincular estudiantes a grupos
Labels: administracion, requisito, M-debe/S

```markdown
## Requisito
RF-11 · Matricular estudiantes en un grupo.

## Historia de usuario
Como administrador, quiero vincular estudiantes a un grupo, para matricularlos en su ficha de formación.

## Criterios de aceptación
- Dado un estudiante y un grupo, cuando los matriculo, entonces ese estudiante aparece en las listas de asistencia y calificaciones de ese grupo.
- Dado un estudiante que ya está en ese grupo, cuando intento matricularlo otra vez, entonces el sistema lo rechaza (RN-12).

## Insumos de diseño
- Tablas: matricula_estudiante, usuarios, grupos
- Pantallas: /admin/matriculas
- Clases: AdminController (matriculas), entidad MatriculaEstudiante
- RNF relacionados: RNF-08
```

## #12 RF-12 · Asignar materias a instructores
Labels: administracion, requisito, M-debe/S

```markdown
## Requisito
RF-12 · Asignar asignaturas y grupos a los instructores (carga académica).

## Historia de usuario
Como administrador, quiero asignar materias a instructores, para definir la carga académica del periodo.

## Criterios de aceptación
- Dada una asignación instructor + materia + grupo, cuando se guarda, entonces se genera la carga académica que usan asistencia, notas y foros.
- Dada una asignación que ya existe, cuando intento crearla otra vez, entonces el sistema muestra el error y no la duplica.

## Insumos de diseño
- Tablas: carga_academica, usuarios, asignaturas, grupos
- Pantallas: /admin/carga-academica
- Clases: AdminController (carga), entidad CargaAcademica
- Diagrama: entidad-relación (docs/diagramas/01)
- RNF relacionados: RNF-08
```

## #13 RF-13 · Registrar asistencia masiva
Labels: asistencia, requisito, M-debe/S

```markdown
## Requisito
RF-13 · Registrar la asistencia de todo el grupo en una sola operación, eligiendo carga (materia + grupo) y fecha.

## Historia de usuario
Como instructor, quiero registrar la asistencia masiva de un grupo en una fecha, para agilizar el control diario.

## Criterios de aceptación
- Dado que elijo una carga propia y una fecha, cuando cargo la lista, entonces veo a los estudiantes matriculados en ese grupo para marcarlos en una sola pantalla.
- Dado que guardo la asistencia, entonces queda un registro por estudiante con estado PRESENTE, FALLA o EXCUSA para esa fecha.
- Si vuelvo a guardar la misma fecha, el registro se actualiza en vez de duplicarse.

## Insumos de diseño
- Tablas: asistencia, matricula_estudiante, carga_academica
- Pantallas: /instructor/asistencia
- Clases: InstructorController (asistencia), entidad Asistencia, enum EstadoAsistencia
- Diagrama: secuencia de asistencia (docs/diagramas/07)
- RNF relacionados: RNF-05 (fricción cero)
```

## #14 RF-14 · Calcular % de inasistencias
Labels: asistencia, requisito, M-debe/S

```markdown
## Requisito
RF-14 · Calcular automáticamente el porcentaje de inasistencia por estudiante y asignatura.

## Historia de usuario
Como sistema, quiero calcular el % de inasistencias por estudiante y asignatura, para alimentar las alertas de riesgo.

## Criterios de aceptación
- Dado un conjunto de registros, cuando se calcula, entonces el porcentaje es (clases con FALLA / total de clases registradas) x 100 (RN-07).
- Dado un estudiante sin registros todavía, entonces su porcentaje es 0.
- La EXCUSA cuenta en el total de clases, pero no suma como falla.

## Insumos de diseño
- Tablas: asistencia
- Clases: AsistenciaService.porcentajeFallas, AsistenciaRepository (conteos por matrícula y carga)
- Pantallas: /instructor/indicadores, /estudiante/boletin
- RNF relacionados: RNF-04
```

## #15 RF-15 · Interfaz ágil de asistencia
Labels: asistencia, requisito, M-debe/S

```markdown
## Requisito
RF-15 · Mostrar una interfaz ágil para tomar asistencia en pocos pasos (fricción cero).

## Historia de usuario
Como instructor, quiero una interfaz ágil para tomar asistencia, para hacerlo en menos de un minuto por grupo.

## Criterios de aceptación
- Dado un grupo cargado, cuando marco la asistencia, entonces no se piden pasos ni confirmaciones adicionales.
- El estado por defecto es PRESENTE, así que solo se cambian las excepciones (FALLA o EXCUSA).

## Insumos de diseño
- Pantallas: /instructor/asistencia
- Clases: InstructorController.asistencia
- Guía de estilos: acciones masivas en un solo clic (documento de Historias de Usuario, sección 5)
- RNF relacionados: RNF-05 (fricción cero), RNF-06 (responsiva)
```

## #16 RF-16 · Registrar calificaciones por evidencia
Labels: calificaciones, requisito, M-debe/S

```markdown
## Requisito
RF-16 · Registrar calificaciones por Desempeño, Conocimiento y Producto.

## Historia de usuario
Como instructor, quiero registrar notas por las tres evidencias, para evaluar integralmente al estudiante.

## Criterios de aceptación
- Dada una nota por evidencia entre 0.0 y 5.0, cuando la guardo, entonces queda asociada al estudiante y a la carga (materia y grupo).
- Dada una nota fuera de rango, cuando intento guardarla, entonces el sistema muestra el error y no la guarda.

## Insumos de diseño
- Tablas: calificacion, matricula_estudiante, carga_academica
- Pantallas: /instructor/calificaciones
- Clases: InstructorController (calificaciones), CalificacionService.validar
- RNF relacionados: RNF-03, RNF-08
```

## #17 RF-17 · Editar calificaciones registradas
Labels: calificaciones, requisito, M-debe/S

```markdown
## Requisito
RF-17 · Editar las calificaciones ya registradas desde el panel en cuadrícula.

## Historia de usuario
Como instructor, quiero editar notas ya registradas, para corregir errores antes del cierre del corte.

## Criterios de aceptación
- Dado un cambio en una evidencia, cuando lo guardo, entonces el promedio y el boletín del estudiante se actualizan de inmediato.
- Dado un estudiante sin calificación previa en esa carga, cuando ingreso una nota, entonces se crea el registro.

## Insumos de diseño
- Tablas: calificacion
- Pantallas: /instructor/calificaciones (la cuadrícula carga los valores actuales)
- Clases: InstructorController.guardarCalificaciones (upsert por matrícula y carga)
- RNF relacionados: RNF-04
```

## #18 RF-18 · Calcular promedio final en tiempo real
Labels: calificaciones, requisito, M-debe/S

```markdown
## Requisito
RF-18 · Calcular el promedio final de la asignatura automáticamente al guardar cualquier evidencia.

## Historia de usuario
Como sistema, quiero calcular el promedio final en tiempo real, para que instructor y estudiante vean siempre el estado actualizado.

## Criterios de aceptación
- Dadas las evidencias registradas, cuando cualquiera cambia, entonces el promedio se recalcula al guardar.
- El promedio es la media de las evidencias que tengan nota (pesos iguales, decisión E4a). Si ninguna evidencia tiene nota, el promedio queda vacío.
- El promedio final no se edita a mano: se calcula (RN-06).

## Insumos de diseño
- Tablas: calificacion (promedio_final)
- Clases: CalificacionService.calcularPromedio
- Pantallas: /instructor/calificaciones, /instructor/indicadores, /estudiante/boletin
- RNF relacionados: RNF-04, RNF-08
```

## #19 RF-19 · Alertar riesgo por nota baja
Labels: calificaciones, requisito, M-debe/S

```markdown
## Requisito
RF-19 · Resaltar a los estudiantes en riesgo por promedio bajo.

## Historia de usuario
Como sistema, quiero resaltar a los estudiantes con promedio bajo, para que el instructor detecte el riesgo a tiempo.

## Criterios de aceptación
- Dado un promedio menor que la nota mínima aprobatoria (3.0, escala 0.0 a 5.0), cuando se muestra el panel, entonces el estudiante aparece resaltado en rojo.
- Dado un promedio igual a 3.0, entonces no se marca como riesgo por nota.

## Insumos de diseño
- Pantallas: /instructor/calificaciones (fila resaltada), /instructor/indicadores (etiqueta "Nota baja")
- Clases: CalificacionService.esRiesgoNota (NOTA_MINIMA = 3.0)
- Guía de estilos: rojo #DC2626 para nota baja
- RNF relacionados: RNF-06
```

## #20 RF-20 · Alertar riesgo por inasistencias
Labels: calificaciones, requisito, M-debe/S

```markdown
## Requisito
RF-20 · Resaltar a los estudiantes en riesgo por inasistencias superiores al 15%.

## Historia de usuario
Como sistema, quiero resaltar a los estudiantes con más de 15% de inasistencias, para anticipar el riesgo de deserción.

## Criterios de aceptación
- Dado un porcentaje de inasistencias mayor que 15%, cuando se muestra el panel, entonces el estudiante aparece resaltado en ámbar, distinto del rojo de nota baja.
- Dado un porcentaje igual a 15%, entonces no se marca como riesgo por fallas (la regla es mayor que 15%, RN-08).

## Insumos de diseño
- Pantallas: /instructor/indicadores (etiqueta "Fallas > 15%")
- Clases: AsistenciaService.esRiesgoFallas
- Guía de estilos: ámbar #F59E0B para fallas, diferente del rojo de nota
- RNF relacionados: RNF-06
```

## #21 RF-21 · Boletín digital del estudiante
Labels: calificaciones, requisito, S-deberia

```markdown
## Requisito
RF-21 · Mostrar al estudiante su boletín digital con notas y fallas en tiempo real.

## Historia de usuario
Como estudiante, quiero ver mi boletín digital, para conocer mi estado académico en todo momento.

## Criterios de aceptación
- Dadas mis notas y fallas registradas, cuando abro el boletín, entonces veo por asignatura las tres evidencias, el promedio y el % de fallas actualizados.
- Solo veo mi propia información (RN-04); no puedo ver el boletín de otro estudiante.

## Insumos de diseño
- Tablas: calificacion, asistencia, matricula_estudiante, carga_academica
- Pantallas: /estudiante/boletin
- Clases: EstudianteController.boletin
- RNF relacionados: RNF-04, RNF-06

Prioridad: S (debería). Es importante para el estudiante, pero el cierre de notas del instructor no depende de esta pantalla.
```

## #22 RF-22 · Crear foros temáticos
Labels: foros, requisito, C-podria

```markdown
## Requisito
RF-22 · Crear foros temáticos asociados a una materia y un grupo (carga académica).

## Historia de usuario
Como instructor, quiero crear foros para mi materia y grupo, para habilitar discusión académica dirigida.

## Criterios de aceptación
- Dado un título, descripción y fecha límite, cuando creo el foro sobre una de mis cargas, entonces solo lo ven el instructor dueño y los estudiantes matriculados en ese grupo.
- Dado un estudiante, cuando abre el listado de foros, entonces solo ve los foros de los grupos donde está matriculado.

## Insumos de diseño
- Tablas: foro, carga_academica
- Pantallas: /foros (formulario solo para instructores)
- Clases: ForoController.crear, ForoController.lista (filtra por cargas visibles)
- RNF relacionados: RNF-08

Prioridad: C (podría) según el MoSCoW del dossier; ya quedó implementado en E4a.
```

## #23 RF-23 · Participar en foros
Labels: foros, requisito, C-podria

```markdown
## Requisito
RF-23 · Participar en los foros respondiendo en orden cronológico.

## Historia de usuario
Como estudiante, quiero responder en el hilo principal, para discutir con mis compañeros de forma organizada.

## Criterios de aceptación
- Dado un foro abierto de mi grupo, cuando publico una respuesta, entonces aparece en el hilo respetando el orden de publicación.
- Dado un estudiante que no está matriculado en el grupo del foro, cuando intenta abrirlo o publicar, entonces el sistema lo rechaza y lo devuelve al listado.

## Insumos de diseño
- Tablas: comentario_foro, foro, matricula_estudiante
- Pantallas: /foros/{id}
- Clases: ForoController.comentar, ForoController.puedeVer
- RNF relacionados: RNF-08
```

## #24 RF-24 · Cerrar un foro
Labels: foros, requisito, C-podria

```markdown
## Requisito
RF-24 · Cerrar un foro para deshabilitar nuevas respuestas.

## Historia de usuario
Como instructor, quiero cerrar un foro, para detener nuevas respuestas una vez cumplido su propósito.

## Criterios de aceptación
- Dado un foro cerrado, cuando un estudiante intenta responder, entonces el sistema lo impide pero el historial sigue visible.
- Lo mismo aplica si ya pasó la fecha límite del foro.
- Solo el instructor dueño del foro puede cerrarlo.

## Insumos de diseño
- Tablas: foro (campo cerrado, fecha_limite)
- Pantallas: /foros/{id}
- Clases: ForoController.cerrar, ForoController.comentar
- Diagrama: estados de Foro (docs/diagramas/08)
- RNF relacionados: RNF-08
```

## #25 RF-25 · Eliminar comentarios de foro
Labels: foros, requisito, C-podria

```markdown
## Requisito
RF-25 · Eliminar comentarios publicados en el foro (moderación).

## Historia de usuario
Como instructor, quiero eliminar comentarios de un foro, para moderar contenido inapropiado.

## Criterios de aceptación
- Dado un comentario inapropiado, cuando el instructor dueño del foro lo elimina, entonces desaparece del hilo para todos.
- Dado un usuario que no es el instructor dueño, entonces no ve la opción de eliminar.

## Insumos de diseño
- Tablas: comentario_foro, foro
- Pantallas: /foros/{id} (botón solo visible para el instructor dueño)
- Clases: ForoController.eliminarComentario
- RNF relacionados: RNF-08
```

---

## Lo que queda por fuera del texto (se hace en la interfaz de GitHub)

- Asignados: ya quedaron asignados en GitHub según los roles del documento 01. Seguridad y calificaciones: Michael Morales (@cynical-maker, también líder del proyecto). Administración: Erick Cantillo (@Erickxz6). Asistencia y boletín: Stiven Conrado (@stivenconrado12-prog). Foros, diseño y diagramas: Aris Guerrero (@guerrerobossa). Nota: en el documento 01 Michael Morales aparecía dos veces (como líder con el apellido mal escrito, "Motales", y como backend); es la misma persona y ya se corrigió en ese documento.
- Hito: crear el hito "E4a" y agregarle los 25 issues, como pide la guía de la actividad.
- Estado en el tablero: no moverlos a Hecho hasta que el PR de la rama-michael se revise y se fusione. Antes de eso quedan como estaban.
