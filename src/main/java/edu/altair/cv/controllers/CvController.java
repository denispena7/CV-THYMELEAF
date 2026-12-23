package edu.altair.cv.controllers;

import java.io.IOException;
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
import edu.altair.cv.services.CvPdfService;
import edu.altair.cv.services.CvService;
import edu.altair.cv.services.ExperienciaService;
import edu.altair.cv.services.FormacionService;
import edu.altair.cv.services.UsuarioService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

/**
 * Controlador encargado de gestionar el editor del currículum y su descarga
 *
 * @author csi26-denis
 * @version 2026
 */
@Controller
@RequiredArgsConstructor
public class CvController
{
    private final UsuarioService usuarioService;
    private final CvService cvService;
    private final AptitudService aptitudService;
    private final ExperienciaService experienciaService;
    private final FormacionService formacionService;
    private final CvPdfService cvPdfService;

    /**
     * Metodo para mostrar el editor con los datos del usuario autenticado
     *
     * @param authentication datos de autenticacion del usuario
     * @param model modelo utilizado para enviar datos a la vista
     * @return nombre de la vista del editor
     */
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
    
    /**
     * Metodo para registrar una experiencia laboral
     *
     * @param experienciaForm formulario con los datos de la experiencia
     * @param authentication datos de autenticacion del usuario
     * @param redirectAttributes atributos para mostrar el mensaje de confirmacion
     * @return redireccion a la vista del editor
     */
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
    
    /**
     * Metodo para registrar una formacion academica
     *
     * @param formacionForm formulario con los datos de la formacion
     * @param authentication datos de autenticacion del usuario
     * @param redirectAttributes atributos para mostrar el mensaje de confirmacion
     * @return redireccion a la vista del editor
     */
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
    
    /**
     * Metodo para registrar una aptitud
     *
     * @param aptitudForm formulario con los datos de la aptitud
     * @param authentication datos de autenticacion del usuario
     * @param redirectAttributes atributos para mostrar el mensaje de confirmacion
     * @return redireccion a la vista del editor
     */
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
    
    /**
     * Metodo para generar y descargar el currículum en formato PDF
     *
     * @param authentication datos de autenticacion del usuario
     * @return respuesta con el archivo PDF y sus cabeceras HTTP
     * @throws IOException si ocurre un error al generar el documento
     */
    @PostMapping("/cv/generar-pdf")
    public ResponseEntity<byte[]> generarPdf(Authentication authentication)
            throws IOException {

        // Recuperamos el usuario autenticado
        Usuario usuario = usuarioService.buscarPorEmail(
                authentication.getName()
        );

        // Recuperamos los datos del currículum
        List<ExperienciaRespForm> experiencias =
                cvService.obtenerExperiencias(usuario.getId());

        List<FormacionRespForm> formaciones =
                cvService.obtenerFormaciones(usuario.getId());

        List<AptitudRespForm> aptitudes =
                cvService.obtenerAptitudes(usuario.getId());

        // Generamos el documento
        byte[] pdf = cvPdfService.generarPdf(
                usuario,
                experiencias,
                formaciones,
                aptitudes
        );

        // Preparamos la descarga
        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_PDF);

        headers.setContentDisposition(
                ContentDisposition.attachment()
                        .filename("curriculum.pdf")
                        .build()
        );

        return new ResponseEntity<>(
                pdf,
                headers,
                HttpStatus.OK
        );
    }
}