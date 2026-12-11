package edu.altair.cv.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.altair.cv.dtos.requests.UsuarioForm;
import edu.altair.cv.dtos.responses.UsuarioRespForm;
import edu.altair.cv.exceptions.EntityNotFoundException;
import edu.altair.cv.mappers.UsuarioMapper;
import edu.altair.cv.models.Usuario;
import edu.altair.cv.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService
{
	private final UsuarioRepository userRepo;
	private final UsuarioMapper mapper;
	
	@Transactional(readOnly = true)
    public Usuario buscarPorId(Long id) {

        return userRepo.findById(id)
                .orElseThrow(() ->
                    new EntityNotFoundException("Usuario no encontrado")
                );
    }
	
	@Transactional(readOnly = true)
    public Usuario buscarPorEmail(String email) {

        return userRepo.findByEmail(email)
                .orElseThrow(() ->
                    new EntityNotFoundException("Usuario no encontrado")
                );
    }
	
	@Transactional(readOnly = true)
	public UsuarioRespForm obtenerAlumno(Long usuarioId)
	{
	       Usuario usuario = userRepo.findById(usuarioId)
	               .orElseThrow(() -> new EntityNotFoundException(
	                       "Usuario no encontrado con el ID: " + usuarioId));

	       return mapper.toUsuarioResponseDto(usuario);
	}
	
    @Transactional
    public UsuarioRespForm actualizar(Long usuarioId, UsuarioForm dto) 
    {

        Usuario usuario = userRepo.findById(usuarioId)
                .orElseThrow(() ->
                    new EntityNotFoundException("Usuario no encontrado")
                );

        usuario.setNombre(dto.getNombre());
        usuario.setApellidos(dto.getApellidos());
        usuario.setTelefono(dto.getTelefono());
        usuario.setEmail(dto.getEmail());

        Usuario guardado = userRepo.save(usuario);

        return mapper.toUsuarioResponseDto(guardado);
    }
}
