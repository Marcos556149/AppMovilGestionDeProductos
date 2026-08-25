package com.example.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO que representa la petición de un login
 * @param username el nombre del usuario
 * @param password la contraseña del usuario
 */
public record LoginRequestDTO(@NotBlank String username,
                              @NotBlank String password) {
}
