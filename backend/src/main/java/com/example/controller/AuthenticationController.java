package com.example.controller;

import com.example.dto.request.LoginRequestDTO;
import com.example.dto.response.AuthResponseDTO;
import com.example.service.UserDetailsServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador que permite gestionar la autenticación de usuarios
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    /**
     * El servicio que permite autenticar al usuario y obtener datos del mismo
     */
    private final UserDetailsServiceImpl userDetailsService;

    /**
     * Endpoint encargado del login de un determinado usuario
     * @param loginRequestDTO los datos del usuario que se desea autenticar
     * @return un {@link ResponseEntity} con código de estado 200 y los datos del usuario autenticado
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO){
        AuthResponseDTO authResponseDTO=userDetailsService.login(loginRequestDTO);
        return ResponseEntity.ok(authResponseDTO);
    }
}
