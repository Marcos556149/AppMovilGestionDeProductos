package com.example.dto.request;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.model.Producto;

import java.math.BigDecimal;


/**
 * DTO que representa los datos de creación de un {@link Producto}
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductoCreateRequestDTO {

    /**
     * Código del producto, con sus respectivas restricciones
     */
    @NotBlank(message = "El código del producto no debe estar vacío")
    @Size(max = 100,message = "El código del producto no debe superar los 100 caracteres")
    private String codigoProducto;

    /**
     * Nombre del producto, con sus respectivas restricciones
     */
    @NotBlank(message = "El nombre del producto no debe estar vacío")
    @Size(max = 100,message = "El nombre del producto no debe superar los 100 caracteres")
    private String nombreProducto;

    /**
     * Precio del producto, con sus respectivas restricciones
     */
    @NotNull(message = "El precio del producto no debe ser nulo")
    @Digits(integer = 10, fraction = 2, message = "El precio del producto debe tener como mucho 10 dígitos enteros y 2 decimales")
    private BigDecimal precioProducto;

    /**
     * Stock del producto, con sus respectivas restricciones
     */
    @NotNull(message = "El stock del producto no debe ser nulo")
    @Digits(integer = 10, fraction = 2, message = "El stock del producto debe tener como mucho 10 dígitos enteros y 2 decimales")
    private BigDecimal stockProducto;

    /**
     * Stock mínimo del producto, con sus respectivas restricciones
     */
    @NotNull(message = "El stock mínimo del producto no debe ser nulo")
    @Digits(integer = 10, fraction = 2, message = "El stock mínimo del producto debe tener como mucho 10 dígitos enteros y 2 decimales")
    private BigDecimal stockMinimoProducto;
}
