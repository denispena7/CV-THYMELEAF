package edu.altair.cv.security;

import java.util.Collections;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import edu.altair.cv.models.Usuario;
import edu.altair.cv.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

/**
 * Servicio encargado de cargar los datos de usuario para Spring Security
 *
 * @author csi26-denis
 * @version 2026
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService
{
	private final UsuarioRepository userRepo;
	
	/**
	 * Metodo para buscar un usuario mediante su correo electronico
	 *
	 * @param email correo electronico utilizado como nombre de usuario
	 * @return datos de autenticacion del usuario
	 * @throws UsernameNotFoundException si no existe un usuario con ese correo
	 */
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException
	{
        Usuario usuario = userRepo.findByEmail(email)
                .orElseThrow(() ->
                    new UsernameNotFoundException(
                        "Usuario no encontrado: " + email
                    )
                );

        return User.withUsername(usuario.getEmail())
                .password(usuario.getContrasenia())
                .authorities(Collections.emptyList())
                .build();
    }
}
