package com.example.exception.product;

import com.example.dto.error.ErrorResponseDTO.InvalidFieldDTO;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import com.example.model.Producto;

import java.util.List;

/**
 * Clase abstracta que representa todas las excepciones relacionadas con la entidad {@link Producto}
 */
@Getter
public abstract class ProductException extends RuntimeException {

    /**
     * El código HTTP que representa el estado del error
     */
    private final HttpStatus status;

    /**
     * El título del error
     */
    private final String title;

    /**
     * Lista de {@link InvalidFieldDTO} con los campos inválidos
     */
    private final List<InvalidFieldDTO> invalidFields;

    /**
     * Constructor que incluye el mensaje, el código HTTP y el título del error
     * @param message el mensaje de la excepción
     * @param status el código HTTP asociado al error
     * @param title el título del error
     */
    ProductException(String message,HttpStatus status, String title) {
        super(message);
        this.status=status;
        this.title=title;
        this.invalidFields=null;
    }

    /**
     * Constructor que incluye el mensaje, el código HTTP, el título del error y la lista de {@link InvalidFieldDTO} con los campos inválidos
     * @param message el mensaje de la excepción
     * @param status el código HTTP asociado al error
     * @param title el título del error
     * @param invalidFields la lista de {@link InvalidFieldDTO} con los campos inválidos
     */
    ProductException(String message, HttpStatus status, String title, List<InvalidFieldDTO> invalidFields){
        super(message);
        this.status=status;
        this.title=title;
        this.invalidFields=invalidFields;
    }
}
