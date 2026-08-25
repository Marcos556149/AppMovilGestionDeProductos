-- Insertar algunas filas de prueba sobre la tabla producto
INSERT INTO spring_security_sessions.producto (
	codigo_producto,
	nombre_producto,
	precio_producto,
	stock_producto,
	stock_minimo_producto
)
VALUES 
	('P1','Salchichas',800.50,40,10),
	('P2','Pan',1100,20,10),
	('P3','Galletas',900,20,15),
	('P4','Gaseosa',2500,25,10),
	('P5','Cerveza',3300,20,18),
	('P6','Mayonesa',1200.50,30,15),
	('P7','Pescado',8000,15,10),
	('P8','Carne',19000,10,5),
	('P9','Pollo',3500,30,20),
	('P10','Semitas',200,50,20),
	('P11','Papa',1000,30,10),
	('P12','Tomate',2000,20,5),
	('P13','Lentejas',1200,30,15),
	('P14','Fideos',1300,10,10),
	('P15','Arroz',900,5,10);

-- Insertar algunas filas de ejemplo en la tabla usuario
INSERT INTO spring_security_sessions.usuario (
	nombre_usuario,
	contrasenia_usuario
)
VALUES
	('Marcos','$2a$10$ONVA8cdiJVZIJxn3eHwSI.jzqWP.T4Onv3eRm/5SOXMntihtaTX5.'),
	('Jose','$2a$10$ONVA8cdiJVZIJxn3eHwSI.jzqWP.T4Onv3eRm/5SOXMntihtaTX5.'),
	('Leo','$2a$10$ONVA8cdiJVZIJxn3eHwSI.jzqWP.T4Onv3eRm/5SOXMntihtaTX5.'),
	('Marisa','$2a$10$ONVA8cdiJVZIJxn3eHwSI.jzqWP.T4Onv3eRm/5SOXMntihtaTX5.'),
	('Eli','$2a$10$ONVA8cdiJVZIJxn3eHwSI.jzqWP.T4Onv3eRm/5SOXMntihtaTX5.');

-- Insertar algunas filas de ejemplo en la tabla rol
INSERT INTO spring_security_sessions.rol (
	nombre_rol
)
VALUES
	('ADMIN'),
	('USER'),
	('GUEST');

-- Insertar algunas filas de ejemplo en la tabla usuario_rol
INSERT INTO spring_security_sessions.usuario_rol (
	id_usuario,
	id_rol
)
VALUES
	(1,1),
	(1,2),
	(2,2),
	(3,2),
	(4,3),
	(5,2),
	(5,3);

-- Insertar algunas filas de ejemplo en la tabla permiso
INSERT INTO spring_security_sessions.permiso (
	nombre_permiso
)
VALUES
	('PRODUCT_CREATE'),
	('PRODUCT_READ'),
	('PRODUCT_UPDATE'),
	('PRODUCT_DELETE');

-- Insertar algunas filas de ejemplo en la tabla rol_permiso
INSERT INTO spring_security_sessions.rol_permiso(
	id_rol,
	id_permiso
)
VALUES
	(1,1),
	(1,2),
	(1,3),
	(1,4),
	(2,2),
	(3,2);

