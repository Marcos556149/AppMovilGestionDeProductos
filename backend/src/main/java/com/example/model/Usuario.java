package com.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

/**
 * Esta entidad representa a los usuarios del sistema, con sus respectivos
 * atributos y las anotaciones necesarias para que Hibernate haga su mapeo a
 * tabla en la bd y viceversa
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="usuario",schema = "spring_security_sessions")
@SequenceGenerator(
        name = "usuario_seq",
        sequenceName = "spring_security_sessions.usuario_seq",
        allocationSize = 1
)
public class Usuario {

    /**
     * <p>
     *     Es el identificador único del usuario, generado automáticamente de forma secuencial.
     * </p>
     * <p>
     *     Cuando Hibernate necesite el próximo valor de la secuencia, se lo pedirá
     *     a la secuencia {@code usuario_seq} definida a nivel de clase
     * </p>
     * <p>
     *     El valor de {@code allocationSize} está seteado en 1, lo que significa que cada
     *     vez que Hibernate solicite el próximo valor de la secuencia a la bd, este
     *     reservará 1 valor a nivel de memoria
     * </p>
     */
    @Id
    @Column(name = "id_usuario")
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "usuario_seq"
    )
    private Long idUsuario;

    /**
     * Es el nombre del usuario
     */
    @Column(name = "nombre_usuario")
    private String nombreUsuario;

    /**
     * Es la contraseña del usuario
     */
    @Column(name = "contrasenia_usuario")
    private String contraseniaUsuario;

    /**
     * <p>
     *     Lado inverso de la relación bidireccional con la entidad {@link UsuarioRol}
     * </p>
     * <p>
     *     Mapea la relación uno a muchos mediante la anotación {@code @OneToMany}
     * </p>
     */
    @OneToMany(mappedBy = "usuario")
    private Set<UsuarioRol> usuarioRoles;

    /**
     * Indica si la cuenta del usuario está activa o desactivada
     */
    @Column(name = "is_enabled")
    private boolean isEnabled;

    /**
     * Controla si la cuenta del usuario ha expirado por tiempo
     */
    @Column(name = "account_no_expired")
    private boolean accountNoExpired;

    /**
     * Indica si la cuenta está bloqueada
     */
    @Column(name = "account_no_locked")
    private boolean accountNoLocked;

    /**
     * Define si las credenciales (la contraseña) han expirado
     */
    @Column(name = "credential_no_expired")
    private boolean credentialNoExpired;
}
