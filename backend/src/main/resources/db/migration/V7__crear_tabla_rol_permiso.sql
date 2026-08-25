-- Creación de la tabla rol_permiso
CREATE TABLE spring_security_sessions.rol_permiso(
	id_rol_permiso BIGINT DEFAULT nextval('spring_security_sessions.rol_permiso_seq'),
	id_rol BIGINT,
	id_permiso BIGINT,
	CONSTRAINT pk_rol_permiso
		PRIMARY KEY(id_rol_permiso),
	CONSTRAINT fk_rol_permiso_rol
		FOREIGN KEY(id_rol)
		REFERENCES spring_security_sessions.rol(id_rol)
		ON UPDATE CASCADE
		ON DELETE CASCADE,
	CONSTRAINT fk_rol_permiso_permiso
		FOREIGN KEY(id_permiso)
		REFERENCES spring_security_sessions.permiso(id_permiso)
		ON UPDATE CASCADE
		ON DELETE CASCADE
);