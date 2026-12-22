package edu.altair.cv.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.altair.cv.dtos.CvForm;
import edu.altair.cv.dtos.requests.AptitudForm;
import edu.altair.cv.dtos.requests.ExperienciaForm;
import edu.altair.cv.dtos.requests.FormacionForm;
import edu.altair.cv.dtos.responses.AptitudRespForm;
import edu.altair.cv.dtos.responses.ExperienciaRespForm;
import edu.altair.cv.dtos.responses.FormacionRespForm;
import edu.altair.cv.models.Usuario;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CvService
{
	private final UsuarioService userService;
	private final ExperienciaService experienciaService;
	private final FormacionService formacionService;
	private final AptitudService aptitudService;
	
    // Recuperar experiencias del usuario
    @Transactional(readOnly = true)
    public List<ExperienciaRespForm> obtenerExperiencias(Long usuarioId) {

        return experienciaService.obtenerExpsUsuarios(usuarioId);
    }
    
    @Transactional(readOnly = true)
    public List<FormacionRespForm> obtenerFormaciones(Long usuarioId) {

        return formacionService.obtenerFormsUsuarios(usuarioId);
    }

    @Transactional(readOnly = true)
    public List<AptitudRespForm> obtenerAptitudes(Long usuarioId) {

        return aptitudService.obtenerAptsUsuarios(usuarioId);
    }
	
	@Transactional
	public void guardarCV(Long usuarioId, CvForm cvForm)
	{
        // 1. Comprobar que el usuario existe
        Usuario usuario = userService.buscarPorId(usuarioId);

        // 2. Procesar experiencias
        for (ExperienciaForm exp : cvForm.getExperiencias()) 
        {
            if (exp.getId() == null) {
                experienciaService.crear(usuario.getId(), exp);
            } else {
                experienciaService.actualizar(usuario.getId(), exp);
            }
        }

        // 3. Procesar formaciones
        for (FormacionForm form : cvForm.getFormaciones())
        {
            if (form.getId() == null) {
                formacionService.crear(usuario.getId(), form);
            } else {
                formacionService.actualizar(usuario.getId(), form);
            }
        }

        // 4. Procesar aptitudes
        for (AptitudForm apt : cvForm.getAptitudes()) 
        {
            if (apt.getId() == null) {
                aptitudService.crear(usuario.getId(), apt);
            } else {
                aptitudService.actualizar(usuario.getId(), apt);
            }
        }
	}
}
