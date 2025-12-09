INSERT INTO roles (name) VALUES ('ROLE_USER');
INSERT INTO roles (name) VALUES ('ROLE_RRAA');
INSERT INTO users(username, password) VALUES ('user1','$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06'); --password: 123456
INSERT INTO users(username, password) VALUES ('rraa','$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06'); --password: 123456
INSERT INTO user_roles (user_id, role_id) VALUES (1, 1); -- user1 with ROLE_USER
INSERT INTO user_roles (user_id, role_id) VALUES (2, 2); -- rraa with ROLE_RRAA

INSERT INTO curso(ejcg_nombre) VALUES('Matematica');
INSERT INTO curso(ejcg_nombre) VALUES('Fisica');
INSERT INTO curso(ejcg_nombre) VALUES('Ingles');
INSERT INTO curso(ejcg_nombre) VALUES('Quimica');
INSERT INTO curso(ejcg_nombre) VALUES('Lenguaje');
INSERT INTO curso(ejcg_nombre) VALUES('Historia');

INSERT INTO evaluacione (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (19,'2024-05-07', 'Parcial', 1);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (18,'2023-12-21', 'Final', 1);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (15,'2024-01-09', 'Parcial', 1);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (12,'2025-07-07', 'Final', 2);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (13,'2022-04-15', 'Final', 2);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (20,'2021-08-31', 'Parcial', 2);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (10,'2022-11-18', 'Parcial', 3);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (16,'2024-10-06', 'Parcial', 3);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (18,'2023-10-23', 'Final', 3);

INSERT INTO evaluacione (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (10,'2023-05-07', 'Final', 4);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (15,'2022-12-21', 'Parcial', 4);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (11,'2023-01-09', 'Final', 4);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (20,'2025-07-07', 'Parcial', 5);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (20,'2025-04-15', 'Final', 5);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (19,'2022-08-31', 'Parcial', 5);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (19,'2024-11-18', 'Final', 6);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (14,'2023-10-06', 'Parcial', 6);
INSERT INTO evaluacion (ejcg_nota, ejcg_fecha, ejcg_tipo_evaluacion, curso_id) VALUES (16,'2023-10-23', 'Final', 6);