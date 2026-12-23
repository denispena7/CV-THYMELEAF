package edu.altair.cv.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import edu.altair.cv.security.CustomUserDetailsService;

/**
 * Configuracion de seguridad de la aplicacion
 *
 * @author csi26-denis
 * @version 2026
 */
@Configuration
public class SecurityConfig 
{
    /**
     * Metodo para configurar el codificador de contraseñas
     *
     * @return codificador BCrypt para las contraseñas
     */
    // Codificador de contraseñas
    @Bean
    public PasswordEncoder passwordEncoder() 
    {
        return new BCryptPasswordEncoder();
    }

    /**
     * Metodo para configurar el proveedor de autenticacion
     *
     * @param userDetailsService servicio para cargar los datos del usuario
     * @param passwordEncoder codificador utilizado para comprobar la contraseña
     * @return proveedor de autenticacion configurado
     */
    // Proveedor de autenticación
    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            CustomUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) 
    {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

    /**
     * Metodo para configurar las reglas de seguridad web
     *
     * @param http configuracion de seguridad HTTP
     * @param authenticationProvider proveedor de autenticacion de la aplicacion
     * @return cadena de filtros de seguridad configurada
     * @throws Exception si ocurre un error durante la configuracion
     */
    // Configuración de seguridad web
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            DaoAuthenticationProvider authenticationProvider)
            throws Exception 
    {
        http
            .authenticationProvider(authenticationProvider)

            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/login",
                    "/css/**",
                    "/js/**",
                    "/images/**"
                ).permitAll()
                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .usernameParameter("email")
                .passwordParameter("contrasenia")
                .defaultSuccessUrl("/cv", true)
                .failureUrl("/login?error")
                .permitAll()
            )

            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }
}