package com.example.controller;

import com.example.dto.error.ErrorResponseDTO;
import com.example.exception.product.ProductException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Controlador encargado de manejar las excepciones generadas por los controladores
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Captura los errores de validación de Bean Validation cuando la entrada de un controlador
     * anotada con (@code @Valid) no cumple con las restricciones
     *
     * @param ex la excepción {@code MethodArgumentNotValidException} lanzada automáticamente
     *     por spring
     * @return una respuesta estructurada {@link ErrorResponseDTO} con estado HTTP 400(Bad Request)
     *     que incluye la lista detallada de los campos no válidos
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){

        // Extraemos la lista de errores por cada campo no válido
        List<ErrorResponseDTO.InvalidFieldDTO> invalidFields=ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::mapToInvalidFieldDTO)
                .toList();

        // Construimos la respuesta de error estándar
        ErrorResponseDTO errorResponseDTO=ErrorResponseDTO.builder()
                .title("Error de validación")
                .detail("Uno o más campos enviados no cumplen con los requisitos estipulados")
                .timestamp(LocalDateTime.now())
                .invalidFields(invalidFields)
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDTO);
    }

    /**
     * Convierte un {@link FieldError} de Spring a un DTO {@link ErrorResponseDTO.InvalidFieldDTO}
     *
     * @param fieldError el error de campo capturado durante la validación
     * @return la representación del error en el formato del DTO {@link ErrorResponseDTO.InvalidFieldDTO}
     */
    private ErrorResponseDTO.InvalidFieldDTO mapToInvalidFieldDTO(FieldError fieldError){
        return new ErrorResponseDTO.InvalidFieldDTO(
                fieldError.getField(),
                fieldError.getDefaultMessage()
        );
    }

    /**
     * Captura las excepciones de tipo {@link ProductException}
     * @param ex la excepción capturada
     * @return una respuesta estructurada {@link ErrorResponseDTO} con el estado HTTP
     */
    @ExceptionHandler(ProductException.class)
    public ResponseEntity<ErrorResponseDTO> handleProductException(ProductException ex){

        // Construimos la respuesta de error estándar
        ErrorResponseDTO errorResponseDTO=ErrorResponseDTO.builder()
                .title(ex.getTitle())
                .detail(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .invalidFields(ex.getInvalidFields())
                .build();

        return ResponseEntity.status(ex.getStatus()).body(errorResponseDTO);
    }

    /**
     * Captura las excepciones de tipo {@link BadCredentialsException} y {@link UsernameNotFoundException}
     * @param ex la excepción
     * @return una respuesta estructurada {@link ErrorResponseDTO} con el estado HTTP 401 (UNAUTHORIZED)
     */
    @ExceptionHandler({BadCredentialsException.class, UsernameNotFoundException.class})
    public ResponseEntity<ErrorResponseDTO> handleAuthExceptions(Exception ex) {

        // Construimos la respuesta de error estándar
        ErrorResponseDTO errorResponseDTO = ErrorResponseDTO.builder()
                .title("Error de Autenticación")
                .detail(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponseDTO);
    }
}
