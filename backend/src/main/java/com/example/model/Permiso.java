package com.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Esta entidad representa a los permisos que tiene un determinado rol dentro
 * del sistema, con sus respectivos atributos y las anotaciones necesarias
 * para que Hibernate haga su mapeo a tabla en la bd y viceversa
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "permiso",schema = "spring_security_sessions")
@SequenceGenerator(
        name = "permiso_seq",
        sequenceName = "spring_security_sessions.permiso_seq",
        allocationSize = 1
)
public class Permiso {

    /**
     * <p>
     *     Es el identificador único del permiso, generado automáticamente de forma secuencial.
     * </p>
     * <p>
     *     Cuando Hibernate necesite el próximo valor de la secuencia, se lo pedirá
     *     a la secuencia {@code permiso_seq} definida a nivel de clase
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
            generator = "permiso_seq"
    )
    @Column(name = "id_permiso")
    private Long idPermiso;

    /**
     * <p>
     *     Es el nombre del permiso, representado por el enum {@link EPermiso}
     * </p>
     * <p>
     *     Con {@code @Enumerated(EnumType.String)} le decimos a Hibernate que cuando
     *     persista una entidad de tipo {@link Permiso}, transforme el valor de {@code nombrePermiso} a
     *     {@code String} en la base de datos, y que al recuperar la fila de la bd realize la conversión
     *     inversa hacia el tipo enum {@link EPermiso}
     * </p>
     */
    @Column(name = "nombre_permiso")
    @Enumerated(EnumType.STRING)
    private EPermiso nombrePermiso;
}
