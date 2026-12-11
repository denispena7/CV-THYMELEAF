package edu.altair.cv.mappers;

import org.springframework.stereotype.Component;

import edu.altair.cv.dtos.requests.FormacionForm;
import edu.altair.cv.dtos.responses.FormacionRespForm;
import edu.altair.cv.models.Formacion;

@Component
public class FormacionMapper
{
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
