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

/**
 * Servicio encargado de gestionar las aptitudes de los usuarios
 *
 * @author csi26-denis
 * @version 2026
 */
@Service
@RequiredArgsConstructor
public class AptitudService
{
	private final AptitudRepository aptRepo;
	private final UsuarioRepository userRepo;
	private final AptitudMapper mapper;
	
	/**
	 * Metodo para obtener las aptitudes de un usuario
	 *
	 * @param idUsuario identificador del usuario
	 * @return lista de aptitudes en formato DTO
	 */
	@Transactional(readOnly = true)
	public List<AptitudRespForm> obtenerAptsUsuarios(Long idUsuario)
	{
		return aptRepo.findByUsuario_Id(idUsuario)
	               .stream()
	               .map(mapper::toAptResponseDto)
	               .toList();
	}
	
	/**
	 * Metodo para registrar una nueva aptitud
	 *
	 * @param idUsuario identificador del usuario propietario
	 * @param requestDto formulario con los datos de la aptitud
	 * @return aptitud creada en formato DTO
	 */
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
	
	/**
	 * Metodo para actualizar una aptitud existente
	 *
	 * @param idExp identificador de la aptitud
	 * @param dto formulario con los nuevos datos
	 * @return aptitud actualizada en formato DTO
	 */
	@Transactional
	public AptitudRespForm actualizar(Long idExp, AptitudForm dto) {

	    Aptitud aptExistente = aptRepo.findById(idExp)
	            .orElseThrow(() -> new EntityNotFoundException(
	                    "Aptitud no encontrada con el ID: " + idExp));

	    mapper.actualizarAptitud(aptExistente, dto);

	    Aptitud actualizado = aptRepo.save(aptExistente);

	    return mapper.toAptResponseDto(actualizado);
	}

	/**
	 * Metodo para eliminar una aptitud
	 *
	 * @param id identificador de la aptitud que se desea eliminar
	 */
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
