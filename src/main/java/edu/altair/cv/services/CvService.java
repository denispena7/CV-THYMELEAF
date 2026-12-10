package edu.altair.cv.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.altair.cv.dtos.CvForm;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CvService
{
	private final UsuarioService userService;
//	private final ExperienciaService expRepo;
//	private final FormacionService formRepo;
//	private final AptitudService aptRepo;
	
	@Transactional
	public void guardarCV(Long usuarioId, CvForm cvForm)
	{
//		Usuario usuario = userRepo.findByEmail(cvForm.getUsuario().getEmail())
//	            .orElseThrow(() ->
//	                new EntityNotFoundException("Usuario no encontrado"));
		
        // 1. Actualizar datos del usuario
		userService.actualizar(
                usuarioId,
                cvForm.getUsuario()
        );

	    // 2. Actualizar experiencias

	    // 3. Actualizar formaciones

	    // 4. Actualizar aptitudes
	}
}
