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

@Service
@RequiredArgsConstructor
public class FormacionService
{
	private final FormacionRepository formRepo;
	private final UsuarioRepository userRepo;
	private final FormacionMapper mapper;
	
	@Transactional(readOnly = true)
	public List<FormacionRespForm> obtenerExpsUsuarios(Long idAlumno)
	{
		return formRepo.findByAlumno_IdAlumno(idAlumno)
	               .stream()
	               .map(mapper::toFormResponseDto)
	               .toList();
	}
	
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
	
	@Transactional
	public FormacionRespForm actualizar(Long idForm, FormacionForm dto) {

	    Formacion formExistente = formRepo.findById(idForm)
	            .orElseThrow(() -> new EntityNotFoundException(
	                    "Formación no encontrada con el ID: " + idForm));

	    mapper.actualizarFormacion(formExistente, dto);

	    Formacion actualizado = formRepo.save(formExistente);

	    return mapper.toFormResponseDto(actualizado);
	}

	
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
