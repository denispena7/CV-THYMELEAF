package edu.altair.cv.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.altair.cv.dtos.requests.FormacionForm;
import edu.altair.cv.dtos.responses.FormacionRespForm;
import edu.altair.cv.exceptions.EntityNotFoundException;
import edu.altair.cv.mappers.FormacionMapper;
import edu.altair.cv.models.Formacion;
import edu.altair.cv.models.Usuario;
import edu.altair.cv.repositories.FormacionRepository;
import edu.altair.cv.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

/**
 * Servicio encargado de gestionar la formacion academica
 *
 * @author csi26-denis
 * @version 2026
 */
@Service
@RequiredArgsConstructor
public class FormacionService
{
	private final FormacionRepository formRepo;
	private final UsuarioRepository userRepo;
	private final FormacionMapper mapper;
	
	/**
	 * Metodo para obtener las formaciones de un usuario
	 *
	 * @param idUsuario identificador del usuario
	 * @return lista de formaciones en formato DTO
	 */
	@Transactional(readOnly = true)
	public List<FormacionRespForm> obtenerFormsUsuarios(Long idUsuario)
	{
		return formRepo.findByUsuario_Id(idUsuario)
	               .stream()
	               .map(mapper::toFormResponseDto)
	               .toList();
	}
	
	/**
	 * Metodo para registrar una nueva formacion academica
	 *
	 * @param idUsuario identificador del usuario propietario
	 * @param requestDto formulario con los datos de la formacion
	 * @return formacion creada en formato DTO
	 */
	@Transactional
	public FormacionRespForm crear(Long idUsuario, FormacionForm requestDto)
	{
        Usuario usuario = userRepo.findById(idUsuario)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Usuario no encontrado con el ID: " + idUsuario));

        Formacion formacion = mapper.toFormacionEnt(requestDto);

        formacion.setUsuario(usuario);

        Formacion guardado = formRepo.save(formacion);

        return mapper.toFormResponseDto(guardado);
	}
	
	/**
	 * Metodo para actualizar una formacion academica
	 *
	 * @param idForm identificador de la formacion
	 * @param dto formulario con los nuevos datos
	 * @return formacion actualizada en formato DTO
	 */
	@Transactional
	public FormacionRespForm actualizar(Long idForm, FormacionForm dto) {

	    Formacion formExistente = formRepo.findById(idForm)
	            .orElseThrow(() -> new EntityNotFoundException(
	                    "Formación no encontrada con el ID: " + idForm));

	    mapper.actualizarFormacion(formExistente, dto);

	    Formacion actualizado = formRepo.save(formExistente);

	    return mapper.toFormResponseDto(actualizado);
	}

	
	/**
	 * Metodo para eliminar una formacion academica
	 *
	 * @param id identificador de la formacion que se desea eliminar
	 */
	@Transactional
	public void eliminar(Long id)
	{
       if (!formRepo.existsById(id)) {
           throw new EntityNotFoundException(
                   "Imposible eliminar. Formación no encontrada con el ID: " + id);
       }

       formRepo.deleteById(id);
	}
}
