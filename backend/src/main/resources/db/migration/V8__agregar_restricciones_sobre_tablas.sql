-- Agregar restricciones sobre la tabla producto
ALTER TABLE spring_security_sessions.producto
	-- Validar que siempre el precio del producto sea un valor positivo
	ADD CONSTRAINT chk_precio_producto_positivo
		CHECK (precio_producto >= 0),
	-- Validar que siempre el stock del producto sea un valor positivo
	ADD CONSTRAINT chk_stock_producto_positivo
		CHECK (stock_producto >= 0),
	-- Validar que siempre el stock mínimo del producto sea un valor positivo
	ADD CONSTRAINT chk_stock_minimo_producto_positivo
		CHECK (stock_minimo_producto >= 0);

-- Agregar restricciones sobre la tabla usuario_rol
ALTER TABLE spring_security_sessions.usuario_rol
	-- Validar que la id del usuario nunca sea nula
	ALTER COLUMN id_usuario SET NOT NULL,
	-- Validar que la id del rol nunca sea nula
	ALTER COLUMN id_rol SET NOT NULL,
	-- Validar que la combinación de la id del usuario y la id del rol
	-- sea únicas
	ADD CONSTRAINT uq_id_usuario_id_rol
		UNIQUE (id_usuario,id_rol);

-- Agregar restricciones sobre la tabla rol_permiso
ALTER TABLE spring_security_sessions.rol_permiso
	-- Validar que la id del rol nunca sea nula
	ALTER COLUMN id_rol SET NOT NULL,
	-- Validar que la id del permiso nunca sea nula
	ALTER COLUMN id_permiso SET NOT NULL,
	-- Validar que la combinación de la id del rol y la id del permiso
	-- sea única
	ADD CONSTRAINT uq_id_rol_id_permiso
		UNIQUE (id_rol,id_permiso);