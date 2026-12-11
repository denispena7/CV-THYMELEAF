package edu.altair.cv.mappers;

import org.springframework.stereotype.Component;

import edu.altair.cv.dtos.requests.ExperienciaForm;
import edu.altair.cv.dtos.responses.ExperienciaRespForm;
import edu.altair.cv.models.Experiencia;

@Component
public class ExperienciaMapper
{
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
