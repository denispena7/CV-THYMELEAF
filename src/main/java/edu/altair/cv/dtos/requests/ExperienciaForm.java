package edu.altair.cv.dtos.requests;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExperienciaForm
{
    private Long id;
    private String puesto;
    private String empresa;
    private String ciudad;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private boolean esActual;
}