-- Crear la secuencia de la tabla usuario
CREATE SEQUENCE spring_security_sessions.usuario_seq
    START WITH 1
    INCREMENT BY 1;

-- Crear la secuencia de la tabla rol
CREATE SEQUENCE spring_security_sessions.rol_seq
    START WITH 1
    INCREMENT BY 1;

-- Crear la secuencia de la tabla usuario_rol
CREATE SEQUENCE spring_security_sessions.usuario_rol_seq
    START WITH 1
    INCREMENT BY 1;