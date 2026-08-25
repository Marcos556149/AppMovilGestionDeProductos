package com.example.service;

import com.example.dto.request.LoginRequestDTO;
import com.example.dto.response.AuthResponseDTO;
import com.example.model.Usuario;
import com.example.repository.UsuarioRepository;
import com.example.util.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    /**
     * El repositorio de {@link Usuario} para obtener el usuario de la base de datos
     */
    private final UsuarioRepository usuarioRepository;

    private final JwtUtils jwtUtils;

    private final PasswordEncoder passwordEncoder;

    /**
     * <p>
     *     Este método es el encargado de cargar el {@link Usuario} de la base de datos
     * </p>
     * <p>
     *     Transforma una entidad {@link Usuario} de nuestra lógica de negocio en un
     *     {@link UserDetails} que Spring Security entiende y usa para autenticar al usuario
     * </p>
     * @param username el nombre de usuario
     * @return un {@link User} el cuál es una implementación de {@link UserDetails}
     * @throws UsernameNotFoundException una excepción que se lanza cuando el usuario no existe
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Busco el usuario por su nombre de usuario, junto con sus roles y permisos
        // Si no existe, lanza una excepción
        Usuario usuario=usuarioRepository.findByUsernameWithRolesAndPermissions(username)
                .orElseThrow(() -> new UsernameNotFoundException("Nombre de usuario y/o contraseña incorrectos"));

        // Creo una lista de authorities
        List<SimpleGrantedAuthority> authorities=new ArrayList<>();

        // Obtengo los roles del usuario y los agrego a la lista de authorities, usando un prefijo "ROLE_"
        usuario.getUsuarioRoles()
                .forEach(usuarioRol -> authorities.add(new SimpleGrantedAuthority("ROLE_"+usuarioRol.getRol().getNombreRol().name())));

        // Obtengo los permisos del usuario y los agrego a la lista de authorities
        usuario.getUsuarioRoles()
                .forEach(usuarioRol -> {
                    usuarioRol.getRol().getRolPermisos()
                            .forEach(rolPermiso -> authorities.add(new SimpleGrantedAuthority(rolPermiso.getPermiso().getNombrePermiso().name())));
                });

        // Creo el user con el nombre de usuario, la contraseña, configuración de cuenta y las authorities
        return new User(usuario.getNombreUsuario(),
                usuario.getContraseniaUsuario(),
                usuario.isEnabled(),
                usuario.isAccountNoExpired(),
                usuario.isCredentialNoExpired(),
                usuario.isAccountNoLocked(),
                authorities);
    }

    /**
     * Método encargado de hacer el login del usuario
     * @param loginRequestDTO el DTO con los datos del usuario que se desea autenticar
     * @return un {@link AuthResponseDTO} con datos del usuario autenticado
     */
    public AuthResponseDTO login(LoginRequestDTO loginRequestDTO){

        // Obtengo el nombre de usuario y la contraseña
        String username=loginRequestDTO.username();
        String password=loginRequestDTO.password();

        // Autenticación del usuario
        Authentication authentication= authenticate(username,password);

        // Guardo la autenticación en el contexto de seguridad
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Genero el token de acceso
        String accessToken=jwtUtils.createToken(authentication);

        // Creo el objeto de respuesta
        AuthResponseDTO authResponseDTO= new AuthResponseDTO(username,"Usuario logeado correctamente",accessToken,true);

        return authResponseDTO;
    }

    /**
     * Método encargado de autenticar un usuario
     * @param username el nombre del usuario
     * @param password la contraseña del usuario
     * @return un {@link Authentication} el cuál es un objeto que representa la autenticación del usuario
     */
    public Authentication authenticate(String username, String password) {

        // Busco el usuario por su nombre de usuario
        UserDetails userDetails=loadUserByUsername(username);

        // Si la contraseña no coincide, lanza una excepción
        if(!passwordEncoder.matches(password,userDetails.getPassword())){
            throw new BadCredentialsException("Nombre de usuario y/o contraseña incorrectos");
        }

        return new UsernamePasswordAuthenticationToken(username,null,userDetails.getAuthorities());
    }
}
