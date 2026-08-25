-- Creación de la tabla productos
CREATE TABLE spring_security_sessions.producto(
	nombre_producto VARCHAR(100),
	codigo_producto VARCHAR(100),
	precio_producto NUMERIC(12,2),
	stock_producto NUMERIC(12,2),
	stock_minimo_producto NUMERIC(12,2),
	CONSTRAINT pk_producto
		PRIMARY KEY(codigo_producto)
);

-- Creación de la tabla usuario
CREATE TABLE spring_security_sessions.usuario(
	id_usuario BIGINT DEFAULT nextval('spring_security_sessions.usuario_seq'),
	nombre_usuario VARCHAR(100),
	contrasenia_usuario VARCHAR(255),
	CONSTRAINT pk_usuario
		PRIMARY KEY(id_usuario)
);

-- Creación de la tabla rol
CREATE TABLE spring_security_sessions.rol(
	id_rol BIGINT DEFAULT nextval('spring_security_sessions.rol_seq'),
	nombre_rol VARCHAR(100),
	CONSTRAINT pk_rol
		PRIMARY KEY(id_rol)
);

-- Creación de la tabla usuario_rol
CREATE TABLE spring_security_sessions.usuario_rol(
	id_usuario_rol BIGINT DEFAULT nextval('spring_security_sessions.usuario_rol_seq'),
	id_usuario BIGINT,
	id_rol BIGINT,
	CONSTRAINT pk_usuario_rol
		PRIMARY KEY(id_usuario_rol),
	CONSTRAINT fk_usuario_rol_usuario
		FOREIGN KEY(id_usuario)
		REFERENCES spring_security_sessions.usuario(id_usuario)
		ON UPDATE CASCADE
		ON DELETE CASCADE,
	CONSTRAINT fk_usuario_rol_rol
		FOREIGN KEY(id_rol)
		REFERENCES spring_security_sessions.rol(id_rol)
		ON UPDATE CASCADE
		ON DELETE CASCADE
);