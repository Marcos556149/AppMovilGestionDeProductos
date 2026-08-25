package com.example.exception.product;

import org.springframework.http.HttpStatus;

/**
 * Excepción que se lanza cuando no se encuentra un producto
 */
public class ProductNotFoundException extends ProductException {

    /**
     * Constructor que incluye el mensaje, el código HTTP y el título del error
     * @param message el mensaje de la excepción
     */
    public ProductNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND,"Producto No Encontrado");
    }
}
