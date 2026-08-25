package com.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Esta entidad representa a los productos del sistema, con sus respectivos
 * atributos y las anotaciones necesarias para que Hibernate haga su mapeo a
 * tabla en la bd y viceversa
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="producto",schema = "spring_security_sessions")
public class Producto {

    /**
     * Es el atributo clave que será mapeado a clave primaria de la tabla producto
     * en la bd
     */
    @Id
    @Column(name = "codigo_producto")
    private String codigoProducto;

    /**
     * Es el nombre del producto
     */
    @Column(name="nombre_producto")
    private String nombreProducto;

    /**
     * Es el precio del producto
     */
    @Column(name = "precio_producto")
    private BigDecimal precioProducto;

    /**
     * Es el stock del producto
     */
    @Column(name="stock_producto")
    private BigDecimal stockProducto;

    /**
     * Es el stock mínimo del producto
     */
    @Column(name="stock_minimo_producto")
    private BigDecimal stockMinimoProducto;
}
