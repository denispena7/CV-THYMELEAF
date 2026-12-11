package edu.altair.cv.dtos.responses;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class FormacionRespForm
{
	private Long id;
    private String centro;
    private String ubicacion;
    private String titulo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private boolean estaEnCurso;
}
