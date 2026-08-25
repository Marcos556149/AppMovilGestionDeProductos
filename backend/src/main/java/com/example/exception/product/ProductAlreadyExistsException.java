package com.example.exception.product;

import org.springframework.http.HttpStatus;

/**
 * Excepción que se lanza cuando se intenta crear un producto que ya existe
 */
public class ProductAlreadyExistsException extends ProductException {

   /**
   * Constructor que incluye el mensaje, el código HTTP y el título del error
   * @param message el mensaje de la excepción
   */
    public ProductAlreadyExistsException(String message) {
        super(message, HttpStatus.CONFLICT,"Producto ya existente");
    }
}
