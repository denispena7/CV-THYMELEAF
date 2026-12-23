package edu.altair.cv.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import edu.altair.cv.models.Usuario;
import lombok.RequiredArgsConstructor;

/**
 * Controlador encargado de mostrar la pagina de inicio de sesion
 *
 * @author csi26-denis
 * @version 2026
 */
@Controller
@RequiredArgsConstructor
public class LoginController
{
    /**
     * Metodo para mostrar el formulario de inicio de sesion
     *
     * @param model modelo utilizado para enviar datos a la vista
     * @return nombre de la vista de inicio de sesion
     */
    @GetMapping("/login")
    public String mostrarLogin(Model model) 
    {
        model.addAttribute("usuario", new Usuario());

        return "login";
    }
}
