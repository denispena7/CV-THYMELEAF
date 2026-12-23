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

/**
 * Servicio encargado de gestionar las experiencias laborales
 *
 * @author csi26-denis
 * @version 2026
 */
@Service
@RequiredArgsConstructor
public class ExperienciaService
{
	private final ExperienciaRepository expRepo;
	private final UsuarioRepository userRepo;
	private final ExperienciaMapper mapper;
	
	/**
	 * Metodo para obtener las experiencias de un usuario
	 *
	 * @param idUsuario identificador del usuario
	 * @return lista de experiencias en formato DTO
	 */
	@Transactional(readOnly = true)
	public List<ExperienciaRespForm> obtenerExpsUsuarios(Long idUsuario)
	{
		return expRepo.findByUsuario_Id(idUsuario)
	               .stream()
	               .map(mapper::toExpResponseDto)
	               .toList();
	}
	
	/**
	 * Metodo para registrar una nueva experiencia laboral
	 *
	 * @param idUsuario identificador del usuario propietario
	 * @param requestDto formulario con los datos de la experiencia
	 * @return experiencia creada en formato DTO
	 */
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
	
	/**
	 * Metodo para actualizar una experiencia laboral
	 *
	 * @param idExp identificador de la experiencia
	 * @param dto formulario con los nuevos datos
	 * @return experiencia actualizada en formato DTO
	 */
	@Transactional
	public ExperienciaRespForm actualizar(Long idExp, ExperienciaForm dto) {

	    Experiencia expExistente = expRepo.findById(idExp)
	            .orElseThrow(() -> new EntityNotFoundException(
	                    "Experiencia no encontrada con el ID: " + idExp));

	    mapper.actualizarExperiencia(expExistente, dto);

	    Experiencia actualizado = expRepo.save(expExistente);

	    return mapper.toExpResponseDto(actualizado);
	}

	/**
	 * Metodo para eliminar una experiencia laboral
	 *
	 * @param id identificador de la experiencia que se desea eliminar
	 */
	@Transactional
	public void eliminar(Long id)
	{
       if (!expRepo.existsById(id)) {
           throw new EntityNotFoundException(
                   "Imposible eliminar. Experiencia no encontrada con el ID: " + id);
       }

       expRepo.deleteById(id);
	}
}
