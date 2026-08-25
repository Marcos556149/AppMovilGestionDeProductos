package com.example.repository;

import com.example.model.Producto;
import com.example.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio encargado de la persistencia en la base de datos de la entidad {@link Usuario}
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

    /**
     * <p>
     *     Consulta que recupera un {@link Usuario} por su nombre de usuario, junto con sus roles y permisos
     * </p>
     * <p>
     *     La anotación {@code @Query} indica que el método {@code findByUsernameWithRolesAndPermissions}
     *     es una consulta personalizada
     * </p>
     * <p>
     *     Se utiliza {@code LEFT JOIN FETCH} para inicializar de forma temprana (Eagerly) las colecciones y entidades
     *     asociadas (roles y permisos). Esto evita la excepción {@code LazyInitializationException} al acceder a ellas
     *     fuera del contexto de persistencia (sesión cerrada) y previene el problema de rendimiento de las consultas N+1.
     * </p>
     * @param username el nombre de usuario a buscar
     * @return un {@link Optional} que contiene el {@link Usuario} encontrado, o vacío si no existe
     */
    @Query("SELECT DISTINCT u FROM Usuario u " +
            "LEFT JOIN FETCH u.usuarioRoles ur " +
            "LEFT JOIN FETCH ur.rol r " +
            "LEFT JOIN FETCH r.rolPermisos rp " +
            "LEFT JOIN FETCH rp.permiso p " +
            "WHERE u.nombreUsuario = :username")
    Optional<Usuario> findByUsernameWithRolesAndPermissions(@Param("username") String username);
}
