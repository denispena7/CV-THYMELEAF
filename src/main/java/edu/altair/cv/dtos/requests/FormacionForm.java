package edu.altair.cv.dtos.requests;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FormacionForm
{
    private Long id;
    private String centro;
    private String ubicacion;
    private String titulo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private boolean estaEnCurso;
}
