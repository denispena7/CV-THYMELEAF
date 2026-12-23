package edu.altair.cv.mappers;

import org.springframework.stereotype.Component;

import edu.altair.cv.dtos.requests.AptitudForm;
import edu.altair.cv.dtos.responses.AptitudRespForm;
import edu.altair.cv.models.Aptitud;

@Component
public class AptitudMapper
{
	public Aptitud toAptitudEnt(AptitudForm dto)
	{
		return new Aptitud(
				dto.getId(),
				dto.getDescripcion(),
				null
		);
	}
	
	public AptitudRespForm toAptResponseDto(Aptitud apt)
	{
		return new AptitudRespForm(
				apt.getIdAptitud(),
				apt.getDescripcion()
		);
	}
	
    public void actualizarAptitud(Aptitud apt, AptitudForm dto) 
    {
        apt.setDescripcion(dto.getDescripcion());
    }
}
