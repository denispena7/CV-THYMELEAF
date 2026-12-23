package edu.altair.cv.mappers;

import org.springframework.stereotype.Component;

import edu.altair.cv.dtos.requests.AptitudForm;
import edu.altair.cv.dtos.responses.AptitudRespForm;
import edu.altair.cv.models.Aptitud;

/**
 * Mapper para la entidad Aptitud y sus DTOs
 *
 * @author csi26-denis
 * @version 2026
 */
@Component
public class AptitudMapper
{
	/**
	 * Metodo para convertir un formulario en una entidad Aptitud
	 *
	 * @param dto formulario con los datos de la aptitud
	 * @return entidad Aptitud creada
	 */
	public Aptitud toAptitudEnt(AptitudForm dto)
	{
		return new Aptitud(
				dto.getId(),
				dto.getDescripcion(),
				null
		);
	}
	
	/**
	 * Metodo para convertir una entidad Aptitud en un DTO de respuesta
	 *
	 * @param apt entidad Aptitud que se desea convertir
	 * @return DTO con los datos de la aptitud
	 */
	public AptitudRespForm toAptResponseDto(Aptitud apt)
	{
		return new AptitudRespForm(
				apt.getIdAptitud(),
				apt.getDescripcion()
		);
	}
	
    /**
     * Metodo para actualizar una aptitud existente
     *
     * @param apt entidad Aptitud que se desea actualizar
     * @param dto formulario con los nuevos datos
     */
    public void actualizarAptitud(Aptitud apt, AptitudForm dto) 
    {
        apt.setDescripcion(dto.getDescripcion());
    }
}
