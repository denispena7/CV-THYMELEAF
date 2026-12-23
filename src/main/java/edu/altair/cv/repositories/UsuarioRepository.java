package edu.altair.cv.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.altair.cv.models.Usuario;

/**
 * Repositorio para la entidad Usuario
 *
 * @author csi26-denis
 * @version 2026
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> 
{
	/**
	 * Metodo para buscar un usuario mediante su correo electronico
	 *
	 * @param email correo electronico del usuario
	 * @return usuario encontrado, si existe
	 */
	Optional<Usuario> findByEmail(String email);
}
