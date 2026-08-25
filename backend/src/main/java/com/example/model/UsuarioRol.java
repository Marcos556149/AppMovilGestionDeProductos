package com.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Esta entidad representa la relación entre los usuarios y roles del sistema, con sus respectivos
 * atributos y las anotaciones necesarias para que Hibernate haga su mapeo a
 * tabla en la bd y viceversa
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "usuario_rol",schema = "spring_security_sessions")
@SequenceGenerator(
        name = "usuario_rol_seq",
        sequenceName = "spring_security_sessions.usuario_rol_seq",
        allocationSize = 1
)
public class UsuarioRol {

    /**
     * <p>
     *     Es el identificador único de la relación entre un usuario y un rol, generado automáticamente de forma secuencial.
     * </p>
     * <p>
     *     Cuando Hibernate necesite el próximo valor de la secuencia, se lo pedirá
     *     a la secuencia {@code usuario_rol_seq} definida a nivel de clase
     * </p>
     * <p>
     *     El valor de {@code allocationSize} está seteado en 1, lo que significa que cada
     *     vez que Hibernate solicite el próximo valor de la secuencia a la bd, este
     *     reservará 1 valor a nivel de memoria
     * </p>
     */
    @Id
    @Column(name = "id_usuario_rol")
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "usuario_rol_seq"
    )
    private Long idUsuarioRol;

    /**
     * <p>
     *     Lado propietario de la relación bidireccional con la entidad {@link Usuario}
     * </p>
     * <p>
     *     Mapea la relación muchos a uno mediante la anotación {@code @ManyToOne}
     * </p>
     * <p>
     *     La anotación {@code fetch = FetchType.LAZY} indica que cuando Hibernate se traiga
     *     de la base de datos la entidad {@link UsuarioRol}, no cargará automáticamente la entidad
     *     {@link Usuario} asociada
     * </p>
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    /**
     * <p>
     *     Lado propietario de la relación unidireccional con la entidad {@link Rol}
     * </p>
     * <p>
     *     Mapea la relación muchos a uno mediante la anotación {@code @ManyToOne}
     * </p>
     * <p>
     *     La anotación {@code fetch = FetchType.LAZY} indica que cuando Hibernate se traiga
     *     de la base de datos la entidad {@link UsuarioRol}, no cargará automáticamente la entidad
     *     {@link Rol} asociada
     * </p>
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_rol")
    private Rol rol;
}
