package edu.altair.cv.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import edu.altair.cv.models.Usuario;
import edu.altair.cv.services.UsuarioService;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class CvController
{
    private final UsuarioService usuarioService;

    @GetMapping("/cv")
    public String mostrarEditor(Authentication authentication, Model model) {

        Usuario usuario = usuarioService.buscarPorEmail(
                authentication.getName()
        );

        model.addAttribute("usuario", usuario);

        return "cv/editor";
    }
}