package edu.altair.cv.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.altair.cv.dtos.requests.AptitudForm;
import edu.altair.cv.dtos.responses.AptitudRespForm;
import edu.altair.cv.exceptions.EntityNotFoundException;
import edu.altair.cv.mappers.AptitudMapper;
import edu.altair.cv.models.Aptitud;
import edu.altair.cv.models.Usuario;
import edu.altair.cv.repositories.AptitudRepository;
import edu.altair.cv.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AptitudService
{
	private final AptitudRepository aptRepo;
	private final UsuarioRepository userRepo;
	private final AptitudMapper mapper;
	
	@Transactional(readOnly = true)
	public List<AptitudRespForm> obtenerAptsUsuarios(Long idAlumno)
	{
		return aptRepo.findByAlumno_IdAlumno(idAlumno)
	               .stream()
	               .map(mapper::toAptResponseDto)
	               .toList();
	}
	
	@Transactional
	public AptitudRespForm crear(Long idUsuario, AptitudForm requestDto)
	{
        Usuario usuario = userRepo.findById(idUsuario)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Usuario no encontrado con el ID: " + idUsuario));

        Aptitud aptitud = mapper.toAptitudEnt(requestDto);

        aptitud.setUsuario(usuario);

        Aptitud guardado = aptRepo.save(aptitud);

        return mapper.toAptResponseDto(guardado);
	}
	
	@Transactional
	public AptitudRespForm actualizar(Long idExp, AptitudForm dto) {

	    Aptitud aptExistente = aptRepo.findById(idExp)
	            .orElseThrow(() -> new EntityNotFoundException(
	                    "Aptitud no encontrada con el ID: " + idExp));

	    mapper.actualizarAptitud(aptExistente, dto);

	    Aptitud actualizado = aptRepo.save(aptExistente);

	    return mapper.toAptResponseDto(actualizado);
	}

	@Transactional
	public void eliminar(Long id)
	{
       if (!aptRepo.existsById(id)) {
           throw new EntityNotFoundException(
                   "Imposible eliminar. Aptitud no encontrada con el ID: " + id);
       }

       aptRepo.deleteById(id);
	}
}
