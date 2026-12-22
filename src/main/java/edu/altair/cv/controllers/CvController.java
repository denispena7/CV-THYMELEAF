package edu.altair.cv.controllers;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import edu.altair.cv.dtos.responses.AptitudRespForm;
import edu.altair.cv.dtos.responses.ExperienciaRespForm;
import edu.altair.cv.dtos.responses.FormacionRespForm;
import edu.altair.cv.models.Usuario;
import edu.altair.cv.services.CvService;
import edu.altair.cv.services.UsuarioService;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class CvController
{
    private final UsuarioService usuarioService;
    private final CvService cvService;

    @GetMapping("/cv")
    public String mostrarEditor(Authentication authentication, Model model) {

        Usuario usuario = usuarioService.buscarPorEmail(
                authentication.getName()
        );

        // Recuperar sus experiencias
        List<ExperienciaRespForm> experiencias =
                cvService.obtenerExperiencias(usuario.getId());
        
        List<FormacionRespForm> formaciones =
                cvService.obtenerFormaciones(usuario.getId());
        
        List<AptitudRespForm> aptitudes =
                cvService.obtenerAptitudes(usuario.getId());
        

        // Enviar datos a la vista
        model.addAttribute("usuario", usuario);
        model.addAttribute("experiencias", experiencias);
        model.addAttribute("formaciones", formaciones);
        	model.addAttribute("aptitudes", aptitudes);

        return "cv/editor";
    }
}