package com.example.dto.error;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;


/**
 * Representa la estructura estándar para las respuestas de error de la API
 */
@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL) // Excluye campos nulos (como invalidFields) en el JSON final
public class ErrorResponseDTO {

    /**
     * El título del error
     */
    private String title;

    /**
     * Información sobre el error
     */
    private String detail;

    /**
     * Fecha y hora en que ocurrió el error
     */
    private LocalDateTime timestamp;

    /**
     * Lista de {@link InvalidFieldDTO} con los campos inválidos
     */
    private List<InvalidFieldDTO> invalidFields;

    /**
     * Representa un error específico en un campo de entrada durante una validación
     */
    @Getter
    @AllArgsConstructor
    public static class InvalidFieldDTO{

        /**
         * El nombre del campo inválido
         */
        private String field;

        /**
         * El mensaje de error asociado al campo inválido
         */
        private String message;
    }
}
