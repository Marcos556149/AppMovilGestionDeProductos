package com.example.config;

import com.example.config.filter.JwtTokenValidator;
import com.example.service.UserDetailsServiceImpl;
import com.example.util.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

/**
 * Configuración de seguridad
 */
@EnableWebSecurity
@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    /**
     * Un objeto de la clase {@link JwtUtils}
     */
    private final JwtUtils jwtUtils;

    /**
     * Aquí configuramos los filtros que se aplicarán a las peticiones HTTP
     * @param httpSecurity es el builder de {@link SecurityFilterChain}
     * @return un {@link SecurityFilterChain} con los filtros configurados
     * @throws Exception porque puede lanzar una excepción
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        return httpSecurity
                // Es necesario desactivarlo cuando trabajamos con JWT
                .csrf(csrf -> csrf.disable())
                // Para que usemos el método de inicio de sesión básico (por ejemplo usando Postman)
                .httpBasic(Customizer.withDefaults())
                // Es necesario poner que sea sin estado, porque vamos a trabajar con JWT
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Aquí configuramos los endpoints que requieren autenticación
                .authorizeHttpRequests(http -> {
                    http.requestMatchers("/api/auth/**")
                            .permitAll()
                            .anyRequest()
                            .authenticated();
                })
                .addFilterBefore(new JwtTokenValidator(jwtUtils), BasicAuthenticationFilter.class)
                .build();
    }

    /**
     * El {@link AuthenticationManager} es el coordinador principal de la autenticación en Spring Security
     * @param authenticationConfiguration sirve para obtener el {@link AuthenticationManager}
     * @return el {@link AuthenticationManager} el cual lo sacamos de {@link AuthenticationConfiguration}
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration){
        return authenticationConfiguration.getAuthenticationManager();

    }

    /**
     * El proveedor de autenticación, en este caso es un {@link DaoAuthenticationProvider},
     * el cual usa un {@link PasswordEncoder} para codificar y verificar las contraseñas, y un
     * {@link UserDetailsServiceImpl} para obtener el usuario de la base de datos
     * @param userDetailsService el servicio personalizado para obtener el usuario de la base de datos
     * @return un {@link DaoAuthenticationProvider} que es el proveedor de autenticación y a su vez
     * es una implementación de {@link AuthenticationProvider}
     */
    @Bean
    public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService){
        // Creo una instancia de DaoAuthenticationProvider y le paso el userDetailsService que recibí como parámetro
        DaoAuthenticationProvider daoAuthenticationProvider=new DaoAuthenticationProvider(userDetailsService);
        // Le paso el passwordEncoder al dao authentication provider
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return daoAuthenticationProvider;
    }

    /**
     * Es el codificador de contraseñas, en este caso es un {@link BCryptPasswordEncoder}
     * @return un {@link BCryptPasswordEncoder} el cuál es una implementación de {@link PasswordEncoder}
     */
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


}
