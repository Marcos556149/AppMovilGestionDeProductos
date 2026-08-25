-- Agregamos columnas necesarias en la tabla usuario para spring security
ALTER TABLE spring_security_sessions.usuario
	ADD COLUMN is_enabled BOOLEAN NOT NULL DEFAULT true,
	ADD COLUMN account_no_expired BOOLEAN NOT NULL DEFAULT true,
	ADD COLUMN account_no_locked BOOLEAN NOT NULL DEFAULT true,
	ADD COLUMN credential_no_expired BOOLEAN NOT NULL DEFAULT true;