-- Creación de la tabla permiso
CREATE TABLE spring_security_sessions.permiso(
	id_permiso BIGINT DEFAULT nextval('spring_security_sessions.permiso_seq'),
	nombre_permiso VARCHAR(100),
	CONSTRAINT pk_permiso
		PRIMARY KEY(id_permiso)
);