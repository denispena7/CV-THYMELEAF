package edu.altair.cv.mappers;

import org.springframework.stereotype.Component;

import edu.altair.cv.dtos.requests.FormacionForm;
import edu.altair.cv.dtos.responses.FormacionRespForm;
import edu.altair.cv.models.Formacion;

/**
 * Mapper para la entidad Formacion y sus DTOs
 *
 * @author csi26-denis
 * @version 2026
 */
@Component
public class FormacionMapper
{
	/**
	 * Metodo para convertir un formulario en una entidad Formacion
	 *
	 * @param dto formulario con los datos de la formacion
	 * @return entidad Formacion creada
	 */
	public Formacion toFormacionEnt(FormacionForm dto)
	{
		return new Formacion(
				dto.getId(),
				dto.getCentro(),
				dto.getUbicacion(),
				dto.getTitulo(),
				dto.getFechaInicio(),
				dto.getFechaFin(),
				dto.isEstaEnCurso(),
				null
		);
	}
	
	/**
	 * Metodo para convertir una entidad Formacion en un DTO de respuesta
	 *
	 * @param form entidad Formacion que se desea convertir
	 * @return DTO con los datos de la formacion
	 */
	public FormacionRespForm toFormResponseDto(Formacion form)
	{
		return new FormacionRespForm(
				form.getIdFormacion(),
				form.getNombreCentro(),
				form.getCiudad(),
				form.getTitulacion(),
				form.getFechaInicio(),
				form.getFechaFin(),
				form.isEstaEnCurso()
		);
	}
	
    /**
     * Metodo para actualizar una formacion existente
     *
     * @param form entidad Formacion que se desea actualizar
     * @param dto formulario con los nuevos datos
     */
    public void actualizarFormacion(Formacion form, FormacionForm dto) 
    {
        form.setNombreCentro(dto.getCentro());
        form.setCiudad(dto.getUbicacion());
        form.setTitulacion(dto.getTitulo());
        form.setFechaInicio(dto.getFechaInicio());
        form.setFechaFin(dto.getFechaFin());
        form.setEstaEnCurso(dto.isEstaEnCurso());
    }
}
