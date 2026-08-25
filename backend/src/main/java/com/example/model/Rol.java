package com.example.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

/**
 * Esta entidad representa a los roles del sistema, con sus respectivos
 * atributos y las anotaciones necesarias para que Hibernate haga su mapeo a
 * tabla en la bd y viceversa
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="rol",schema = "spring_security_sessions")
@SequenceGenerator(
        name = "rol_seq",
        sequenceName = "spring_security_sessions.rol_seq",
        allocationSize = 1
)
public class Rol {

    /**
     * <p>
     *     Es el identificador único del rol, generado automáticamente de forma secuencial.
     * </p>
     * <p>
     *     Cuando Hibernate necesite el próximo valor de la secuencia, se lo pedirá
     *     a la secuencia {@code rol_seq} definida a nivel de clase
     * </p>
     * <p>
     *     El valor de {@code allocationSize} está seteado en 1, lo que significa que cada
     *     vez que Hibernate solicite el próximo valor de la secuencia a la bd, este
     *     reservará 1 valor a nivel de memoria
     * </p>
     */
    @Id
    @Column(name = "id_rol")
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "rol_seq"
    )
    private Long idRol;

    /**
     * <p>
     *     Es el nombre del rol, representado por el enum {@link ERol}
     * </p>
     * <p>
     *     Con {@code @Enumerated(EnumType.String)} le decimos a Hibernate que cuando
     *     persista una entidad de tipo {@link Rol}, transforme el valor de {@code nombreRol} a
     *     {@code String} en la base de datos, y que al recuperar la fila de la bd realize la conversión
     *     inversa hacia el tipo enum {@link ERol}
     * </p>
     */
    @Column(name = "nombre_rol")
    @Enumerated(EnumType.STRING)
    private ERol nombreRol;

    /**
     * <p>
     *     Lado inverso de la relación bidireccional con la entidad {@link RolPermiso}
     * </p>
     * <p>
     *     Mapea la relación uno a muchos mediante la anotación {@code @OneToMany}
     * </p>
     */
    @OneToMany(mappedBy = "rol")
    private Set<RolPermiso> rolPermisos;
}
