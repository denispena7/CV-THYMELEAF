package edu.altair.cv.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.altair.cv.dtos.requests.UsuarioForm;
import edu.altair.cv.dtos.responses.UsuarioRespForm;
import edu.altair.cv.models.Usuario;
import edu.altair.cv.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService
{
	private final UsuarioRepository userRepo;
	
	@Transactional(readOnly = true)
    public Usuario buscarPorEmail(String email) {

        return userRepo.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("Usuario no encontrado")
                );
    }
	
	@Transactional
	public UsuarioRespForm actualizar(UsuarioForm dto) 
	{
	       Usuario usuario = userRepo.findByEmail(dto.getEmail())
	            .orElseThrow(() -> new RuntimeException(
	                    "Alumno no encontrado con el email: " + dto.getEmail()));

	       Usuario guardado = userRepo.save(usuario);

	  //     return mapper.toAlumnoResponseDto(guardado);
	       return null;
	}
}
