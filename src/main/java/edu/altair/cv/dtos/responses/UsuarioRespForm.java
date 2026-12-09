package edu.altair.cv.dtos.responses;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioRespForm
{
	private Long id;
    private String nombre;
    private String apellidos;
    private String telefono;
    private String email;
    private String perfilPRofesional;
    private String descripcion;
}
