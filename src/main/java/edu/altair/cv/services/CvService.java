package edu.altair.cv.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.altair.cv.dtos.CvForm;
import edu.altair.cv.models.Usuario;
import edu.altair.cv.repositories.AptitudRepository;
import edu.altair.cv.repositories.ExperienciaRepository;
import edu.altair.cv.repositories.FormacionRepository;
import edu.altair.cv.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CvService
{
	private final UsuarioRepository userRepo;
	private final ExperienciaRepository expRepo;
	private final FormacionRepository formRepo;
	private final AptitudRepository aptRepo;
	
	@Transactional
	public void guardarCV(Long idUsuario, CvForm cvForm)
	{
		Usuario usuario = userRepo.findById(idUsuario)
	            .orElseThrow(() ->
	                new RuntimeException("Usuario no encontrado"));
		
	    // 1. Actualizar datos personales del usuario

	    // 2. Actualizar experiencias

	    // 3. Actualizar formaciones

	    // 4. Actualizar aptitudes
	}
}
