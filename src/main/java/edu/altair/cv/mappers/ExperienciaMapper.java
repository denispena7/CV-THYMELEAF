package edu.altair.cv.mappers;

import org.springframework.stereotype.Component;

import edu.altair.cv.dtos.requests.ExperienciaForm;
import edu.altair.cv.dtos.responses.ExperienciaRespForm;
import edu.altair.cv.models.Experiencia;

/**
 * Mapper para la entidad Experiencia y sus DTOs
 *
 * @author csi26-denis
 * @version 2026
 */
@Component
public class ExperienciaMapper
{
	/**
	 * Metodo para convertir un formulario en una entidad Experiencia
	 *
	 * @param dto formulario con los datos de la experiencia
	 * @return entidad Experiencia creada
	 */
	public Experiencia toExperienciaEnt(ExperienciaForm dto)
	{
		return new Experiencia(
				dto.getId(),
				dto.getPuesto(),
				dto.getEmpresa(),
				dto.getCiudad(),
				dto.getFechaInicio(),
				dto.getFechaFin(),
				dto.isEsActual(),
				null
		);
	}
	
	/**
	 * Metodo para convertir una entidad Experiencia en un DTO de respuesta
	 *
	 * @param exp entidad Experiencia que se desea convertir
	 * @return DTO con los datos de la experiencia
	 */
	public ExperienciaRespForm toExpResponseDto(Experiencia exp)
	{
		return new ExperienciaRespForm(
				exp.getIdExperiencia(),
				exp.getPuesto(),
				exp.getEmpresa(),
				exp.getCiudad(),
				exp.getFechaInicio(),
				exp.getFechaFin(),
				exp.isEsActual()
		);
	}
	
    /**
     * Metodo para actualizar una experiencia existente
     *
     * @param exp entidad Experiencia que se desea actualizar
     * @param dto formulario con los nuevos datos
     */
    public void actualizarExperiencia(Experiencia exp, ExperienciaForm dto) 
    {
        exp.setPuesto(dto.getPuesto());
        exp.setEmpresa(dto.getEmpresa());
        exp.setCiudad(dto.getCiudad());
        exp.setFechaInicio(dto.getFechaInicio());
        exp.setFechaFin(dto.getFechaFin());
        exp.setEsActual(dto.isEsActual());
    }
}
