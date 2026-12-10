package edu.altair.cv.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UsuarioRespForm
{
	private Long id;
    private String nombre;
    private String apellidos;
    private String telefono;
    private String email;
}
