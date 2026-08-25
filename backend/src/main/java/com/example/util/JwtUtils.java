package com.example.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Esta clase nos permite crear, validar y extraer información de los tokens
 */
@Component
public class JwtUtils {

    /**
     * <p>
     *     Clave secreta privada (secret key) conocida únicamente por el backend
     * </p>
     * <p>
     *     Se utiliza como semilla para firmar y verificar la integridad del JWT mediante algoritmos simétricos (ej. HMAC256)
     * </p>
     * <p>
     *     Se inyecta desde la propiedad 'security.jwt.key.private' del application.properties
     * </p>
     */
    @Value("${security.jwt.key.private}")
    private String privateKey;

    /**
     * <p>
     *     Identificador del emisor del token
     * </p>
     * <p>
     *     Representa el nombre de este servicio o aplicación que firma y emite los JWT
     * </p>
     * <P>
     *     Se configura en el application.properties bajo la propiedad 'security.jwt.user.generator'
     * </P>
     */
    @Value("${security.jwt.user.generator}")
    private String userGenerator;


    /**
     * Método que permite crear un token
     * @param authentication es el usuario autenticado
     * @return un {@link String} que es el token creado
     */
    public String createToken(Authentication authentication){
        // Es el algoritmo de cifrado que se usará para crear el token
        Algorithm algorithm=Algorithm.HMAC256(this.privateKey);

        // Es el nombre del usuario autenticado
        String username=authentication.getPrincipal().toString();

        // Son los roles y permisos del usuario autenticado
        String authorities=authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));

        // Creación del token mediante el patrón builder con los datos obtenidos y datos adicionales como el emisor, la fecha de expiración, etc.
        return JWT.create()
                .withIssuer(this.userGenerator)
                .withSubject(username)
                .withClaim("authorities",authorities)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis()+1800000))
                .withJWTId(UUID.randomUUID().toString())
                .withNotBefore(new Date(System.currentTimeMillis()))
                .sign(algorithm);
    }

    /**
     * Método que permite validar un token
     * @param token el token a validar
     * @return un objeto tipo {@link DecodedJWT} que contiene la información del token validado
     * @throws JWTVerificationException si el token no es válido
     */
    public DecodedJWT validateToken(String token){
        try{
            // El algoritmo para encriptar el token y validar si las firmas coinciden
            Algorithm algorithm=Algorithm.HMAC256(this.privateKey);

            // Construimos el verificador del token JWT y le pasamos los valores que necesitará para validar el token
            JWTVerifier verifier=JWT.require(algorithm)
                    .withIssuer(this.userGenerator)
                    .build();

            // Validamos el token y lo retornamos
            return verifier.verify(token);
        }catch (JWTVerificationException e){
            // Lanzamos una excepción si el token no es válido
            throw new JWTVerificationException("Token inválido");
        }
    }

    /**
     * Método que sirve para extraer el username del token validado
     * @param decodedJWT el token validado
     * @return un {@link String} con el username extraído
     */
    public String extractUsername(DecodedJWT decodedJWT){
        return decodedJWT.getSubject();
    }

    /**
     * Método que permite obtener un {@link Claim} específico dentro de los claims que tiene el token validado
     * @param decodedJWT el token validado
     * @param claimName el nombre del claim a extraer
     * @return un {@link Claim} con el claim extraído
     */
    public Claim getSpecificClaim(DecodedJWT decodedJWT, String claimName){
        return decodedJWT.getClaim(claimName);
    }

    /**
     * Método que sirve para extraer todos los {@link Claim} de un token
     * @param decodedJWT es el token validado
     * @return un {@link Map} que contiene todos los claims del token
     */
    public Map<String, Claim> returnAllClaims(DecodedJWT decodedJWT){
        return decodedJWT.getClaims();
    }
}
