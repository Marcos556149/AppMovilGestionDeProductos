package com.example.dto.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * <p>
 *     DTO que representa la respuesta de un login exitoso
 * </p>
 * <p>
 *     {@code @JsonPropertyOrder} se utiliza para especificar el orden en el que los campos
 *     se serializarán en el JSON.
 * </p>
 * @param username el nombre del usuario
 * @param message el mensaje en caso de que el usuario se logee correctamente
 * @param jwt el token generado
 * @param status el estado del usuario
 */
@JsonPropertyOrder({"username","message","jwt","status"})
public record AuthResponseDTO(String username,
                              String message,
                              String jwt,
                              boolean status) {
}
