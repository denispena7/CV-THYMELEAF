package edu.altair.cv.dtos.responses;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ExperienciaRespForm
{
	private Long id;
    private String puesto;
    private String empresa;
    private String ciudad;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private boolean esActual;
}
