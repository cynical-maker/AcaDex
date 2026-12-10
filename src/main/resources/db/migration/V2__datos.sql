-- ACADEX V2: datos de prueba (contraseña de los 3 usuarios: acadex123, hash BCrypt)
-- CAMBIAR en cuanto se despliegue a un entorno real.

insert into usuarios (documento, nombre, apellido, correo, contrasenia_hash, rol, activo) values
 ('1001', 'Admin',    'Acadex',    'admin@acadex.edu.co',     '$2b$10$/OpP1NTKPgNuSKb3dtU7R.OL9LrEUe0bK2Nq2ts/XuTdfoH3eu4Jq', 'ADMIN',      true),
 ('1002', 'Laura',    'Instructora','instructor@acadex.edu.co','$2b$10$/OpP1NTKPgNuSKb3dtU7R.OL9LrEUe0bK2Nq2ts/XuTdfoH3eu4Jq', 'INSTRUCTOR', true),
 ('1003', 'Camilo',   'Ruiz',      'estudiante@acadex.edu.co','$2b$10$/OpP1NTKPgNuSKb3dtU7R.OL9LrEUe0bK2Nq2ts/XuTdfoH3eu4Jq', 'ESTUDIANTE', true),
 ('1004', 'Sofia',    'Herrera',   'sofia@acadex.edu.co',     '$2b$10$/OpP1NTKPgNuSKb3dtU7R.OL9LrEUe0bK2Nq2ts/XuTdfoH3eu4Jq', 'ESTUDIANTE', true);

insert into asignaturas (nombre_materia, descripcion) values
 ('Matematicas', 'Algebra y calculo basico'),
 ('Programacion', 'Fundamentos de programacion en Java');

insert into grupos (codigo_ficha, nombre_grupo) values
 ('3230489', 'ADSO Ficha 3230489'),
 ('10-B', 'Grado 10-B');

-- carga_academica: instructor(1002) dicta Matematicas(1) y Programacion(2) en el grupo 3230489(1); Matematicas en 10-B(2)
insert into carga_academica (id_instructor, id_materia, id_grupo) values
 ((select id_usuario from usuarios where correo='instructor@acadex.edu.co'), 1, 1),
 ((select id_usuario from usuarios where correo='instructor@acadex.edu.co'), 2, 1),
 ((select id_usuario from usuarios where correo='instructor@acadex.edu.co'), 1, 2);

-- matriculas: Camilo(1003) y Sofia(1004) en el grupo 1
insert into matricula_estudiante (id_estudiante, id_grupo) values
 ((select id_usuario from usuarios where correo='estudiante@acadex.edu.co'), 1),
 ((select id_usuario from usuarios where correo='sofia@acadex.edu.co'), 1);
