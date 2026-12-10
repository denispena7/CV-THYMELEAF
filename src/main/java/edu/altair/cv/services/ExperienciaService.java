package edu.altair.cv.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.altair.cv.dtos.requests.ExperienciaForm;
import edu.altair.cv.dtos.responses.ExperienciaRespForm;
import edu.altair.cv.exceptions.EntityNotFoundException;
import edu.altair.cv.mappers.ExperienciaMapper;
import edu.altair.cv.models.Experiencia;
import edu.altair.cv.models.Usuario;
import edu.altair.cv.repositories.ExperienciaRepository;
import edu.altair.cv.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExperienciaService
{
	private final ExperienciaRepository expRepo;
	private final UsuarioRepository userRepo;
	private final ExperienciaMapper mapper;
	
	@Transactional(readOnly = true)
	public List<ExperienciaRespForm> obtenerExpsUsuarios(Long idAlumno)
	{
		return expRepo.findByAlumno_IdAlumno(idAlumno)
	               .stream()
	               .map(mapper::toExpResponseDto)
	               .toList();
	}
	
	@Transactional
	public ExperienciaRespForm crear(Long idUsuario, ExperienciaForm requestDto)
	{
        Usuario usuario = userRepo.findById(idUsuario)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Usuario no encontrado con el ID: " + idUsuario));

        Experiencia experiencia = mapper.toExperienciaEnt(requestDto);

        experiencia.setUsuario(usuario);

        Experiencia guardado = expRepo.save(experiencia);

        return mapper.toExpResponseDto(guardado);
	}
}
