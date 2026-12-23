package edu.altair.cv.mappers;

import org.springframework.stereotype.Component;

import edu.altair.cv.dtos.responses.UsuarioRespForm;
import edu.altair.cv.models.Usuario;

/**
 * Mapper para la entidad Usuario y su DTO de respuesta
 *
 * @author csi26-denis
 * @version 2026
 */
@Component
public class UsuarioMapper
{
	/**
	 * Metodo para convertir una entidad Usuario en un DTO de respuesta
	 *
	 * @param usuario entidad Usuario que se desea convertir
	 * @return DTO con los datos del usuario
	 */
	public UsuarioRespForm toUsuarioResponseDto(Usuario usuario)
	{
		return new UsuarioRespForm(
				usuario.getId(),
				usuario.getNombre(),
				usuario.getApellidos(),
				usuario.getTelefono(),
				usuario.getEmail()
		);
	}
}
