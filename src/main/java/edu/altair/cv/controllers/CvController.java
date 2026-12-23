package edu.altair.cv.controllers;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.altair.cv.dtos.requests.AptitudForm;
import edu.altair.cv.dtos.requests.ExperienciaForm;
import edu.altair.cv.dtos.requests.FormacionForm;
import edu.altair.cv.dtos.responses.AptitudRespForm;
import edu.altair.cv.dtos.responses.ExperienciaRespForm;
import edu.altair.cv.dtos.responses.FormacionRespForm;
import edu.altair.cv.models.Usuario;
import edu.altair.cv.services.AptitudService;
import edu.altair.cv.services.CvService;
import edu.altair.cv.services.ExperienciaService;
import edu.altair.cv.services.FormacionService;
import edu.altair.cv.services.UsuarioService;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class CvController
{
    private final UsuarioService usuarioService;
    private final CvService cvService;
    private final AptitudService aptitudService;
    private final ExperienciaService experienciaService;
    private final FormacionService formacionService;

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
        	
        	model.addAttribute("aptitudForm", new AptitudForm());
        	model.addAttribute("experienciaForm", new ExperienciaForm());
        	model.addAttribute("formacionForm", new FormacionForm());

        return "cv/editor";
    }
    
    @PostMapping("/cv/experiencia")
    public String crearExperiencia(
            @ModelAttribute("experienciaForm") ExperienciaForm experienciaForm,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = usuarioService.buscarPorEmail(
                authentication.getName()
        );

        experienciaService.crear(usuario.getId(), experienciaForm);

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                "Experiencia añadida correctamente."
        );

        return "redirect:/cv";
    }
    
    @PostMapping("/cv/educacion")
    public String crearFormacion(
            @ModelAttribute("formacionForm") FormacionForm formacionForm,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = usuarioService.buscarPorEmail(
                authentication.getName()
        );

        formacionService.crear(usuario.getId(), formacionForm);

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                "Formación añadida correctamente."
        );

        return "redirect:/cv";
    }
    
    @PostMapping("/cv/aptitudes")
    public String crearAptitud(
            @ModelAttribute("aptitudForm") AptitudForm aptitudForm,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = usuarioService.buscarPorEmail(
                authentication.getName()
        );

        aptitudService.crear(usuario.getId(), aptitudForm);

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                "Aptitud añadida correctamente."
        );

        return "redirect:/cv";
    }
}