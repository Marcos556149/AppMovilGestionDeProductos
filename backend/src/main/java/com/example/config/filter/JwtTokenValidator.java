package com.example.config.filter;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.example.util.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collection;

/**
 * <p>
 *     Filtro de seguridad que se ejecuta una sola vez por petición HTTP.
 * </p>
 * <p>
 *     Se encarga de interceptar las peticiones salientes/entrantes, extraer el token JWT
 *     desde la cabecera del request, validarlo mediante {@link JwtUtils} y autenticar
 *     al usuario estableciendo su contexto de seguridad en {@link SecurityContextHolder}.
 * </p>
 * <p>
 *     Extiende de {@link OncePerRequestFilter} para garantizar que este filtro se ejecute
 *     exactamente una sola vez por cada petición HTTP realizada a la aplicación,
 * </p>
 */
@RequiredArgsConstructor
public class JwtTokenValidator extends OncePerRequestFilter {

    /**
     * Un objeto de la clase {@link JwtUtils} para validar el token JWT
     */
    private final JwtUtils jwtUtils;

    /**
     * <p>
     *     Intercepta la petición HTTP para validar la presencia y validez de un token JWT.
     * </p>
     * <p>
     *     Si el token es válido, registra la información del usuario y sus permisos en el contexto de Spring Security.
     * </p>
     * @param request petición HTTP entrante
     * @param response respuesta HTTP saliente
     * @param filterChain Cadena de filtros de Spring Security
     * @throws ServletException Si ocurre un error en el procesamiento del servlet.
     * @throws IOException Si ocurre un error de E/S al procesar la petición o respuesta.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String jwtToken=request.getHeader(HttpHeaders.AUTHORIZATION);

        if(jwtToken != null){
            // Se remueve el prefijo "Bearer " (primeros 7 caracteres) para obtener el token puro
            jwtToken=jwtToken.substring(7);

            // Se valida la firma y vigencia del token JWT
            DecodedJWT decodedJWT=jwtUtils.validateToken(jwtToken);

            // Se extrae la identidad (username) y los permisos (authorities) contenidos en los claims del token
            String username=jwtUtils.extractUsername(decodedJWT);
            String stringAuthorities=jwtUtils.getSpecificClaim(decodedJWT,"authorities").asString();

            // Se convierten las autoridades delimitadas por coma a una lista de objetos GrantedAuthority
            Collection<? extends GrantedAuthority> authorities= AuthorityUtils.commaSeparatedStringToAuthorityList(stringAuthorities);

            // Se construye el objeto de autenticación y se registra en el SecurityContext
            SecurityContext context= SecurityContextHolder.getContext();
            Authentication authentication= new UsernamePasswordAuthenticationToken(username,null,authorities);
            context.setAuthentication(authentication);


            SecurityContextHolder.setContext(context);

        }

        // Se continua con la ejecución del resto de filtros de la cadena (incluyendo el filtro de autorización)
        filterChain.doFilter(request,response);
    }
}
