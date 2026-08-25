package com.example.exception.product;

import com.example.dto.error.ErrorResponseDTO.InvalidFieldDTO;
import org.springframework.http.HttpStatus;

import java.util.List;

/**
 * Excepción que se lanza cuando los datos de un producto no son válidos
 */
public class ProductDataNotValidException extends ProductException {

    /**
     * Constructor que incluye el mensaje, el código HTTP y el título del error
     * @param message el mensaje de la excepción
     */
    public ProductDataNotValidException(String message) {
        super(message, HttpStatus.BAD_REQUEST,"Datos de Producto inválidos");
    }

    /**
     * Constructor que incluye el mensaje, el código HTTP, el título del error y la lista de {@link InvalidFieldDTO} con los campos inválidos
     * @param message el mensaje de la excepción
     * @param invalidFields la lista de {@link InvalidFieldDTO} con los campos inválidos
     */
    public ProductDataNotValidException(String message, List<InvalidFieldDTO> invalidFields) {
        super(message, HttpStatus.BAD_REQUEST,"Datos de Producto inválidos", invalidFields);
    }
}
