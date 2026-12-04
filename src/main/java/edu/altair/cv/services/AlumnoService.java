package edu.altair.cv.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.altair.cv.models.Usuario;
import edu.altair.cv.repositories.AlumnoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlumnoService
{
	private final AlumnoRepository alumnoRepository;
	
	@Transactional
	public List<Usuario> crearAlumno()
	{
		return null;
	}
}
