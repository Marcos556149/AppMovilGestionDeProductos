package com.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Esta entidad representa la relación entre los roles y permisos del sistema, con sus respectivos
 * atributos y las anotaciones necesarias para que Hibernate haga su mapeo a
 * tabla en la bd y viceversa
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "rol_permiso",schema = "spring_security_sessions")
@SequenceGenerator(
        name = "rol_permiso_seq",
        sequenceName = "spring_security_sessions.rol_permiso_seq",
        allocationSize = 1
)
public class RolPermiso {

    /**
     * <p>
     *     Es el identificador único de la relación entre un rol y un permiso, generado automáticamente de forma secuencial.
     * </p>
     * <p>
     *     Cuando Hibernate necesite el próximo valor de la secuencia, se lo pedirá
     *     a la secuencia {@code rol_permiso_seq} definida a nivel de clase
     * </p>
     * <p>
     *     El valor de {@code allocationSize} está seteado en 1, lo que significa que cada
     *     vez que Hibernate solicite el próximo valor de la secuencia a la bd, este
     *     reservará 1 valor a nivel de memoria
     * </p>
     */
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "rol_permiso_seq"
    )
    @Column(name = "id_rol_permiso")
    private Long idRolPermiso;

    /**
     * <p>
     *     Lado propietario de la relación bidireccional con la entidad {@link Rol}
     * </p>
     * <p>
     *     Mapea la relación muchos a uno mediante la anotación {@code @ManyToOne}
     * </p>
     * <p>
     *     La anotación {@code fetch = FetchType.LAZY} indica que cuando Hibernate se traiga
     *     de la base de datos la entidad {@link RolPermiso}, no cargará automáticamente la entidad
     *     {@link Rol} asociada
     * </p>
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_rol")
    private Rol rol;

    /**
     * <p>
     *     Lado propietario de la relación unidireccional con la entidad {@link Permiso}
     * </p>
     * <p>
     *     Mapea la relación muchos a uno mediante la anotación {@code @ManyToOne}
     * </p>
     * <p>
     *     La anotación {@code fetch = FetchType.LAZY} indica que cuando Hibernate se traiga
     *     de la base de datos la entidad {@link UsuarioRol}, no cargará automáticamente la entidad
     *     {@link Permiso} asociada
     * </p>
     */
    @ManyToOne
    @JoinColumn(name = "id_permiso")
    private Permiso permiso;
}
