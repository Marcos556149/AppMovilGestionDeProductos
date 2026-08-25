package com.example.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.model.Producto;

import java.math.BigDecimal;

/**
 * DTO que representa la respuesta con los datos de un {@link Producto}
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponseDTO {

    /**
     * Código del producto
     */
    private String codigoProducto;

    /**
     * Nombre del producto
     */
    private String nombreProducto;

    /**
     * Precio del producto
     */
    private BigDecimal precioProducto;

    /**
     * Stock del producto
     */
    private BigDecimal stockProducto;

    /**
     * Stock mínimo del producto
     */
    private BigDecimal stockMinimoProducto;

}
