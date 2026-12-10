package edu.altair.cv.mappers;

import org.springframework.stereotype.Component;

import edu.altair.cv.dtos.responses.UsuarioRespForm;
import edu.altair.cv.models.Usuario;

@Component
public class UsuarioMapper
{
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
