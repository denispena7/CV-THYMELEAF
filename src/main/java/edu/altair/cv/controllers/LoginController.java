package edu.altair.cv.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import edu.altair.cv.models.Usuario;
import edu.altair.cv.services.UsuarioService;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LoginController
{
	private final UsuarioService usuarioService;
	
    @GetMapping("/login")
    public String mostrarLogin(Model model) 
    {
        model.addAttribute("usuario", new Usuario());

        return "login";
    }
	
    @PostMapping("/cv")
    public String acceder(Usuario usuario, Model model) {

        Usuario usuarioEncontrado =
                usuarioService.buscarPorEmail(usuario.getEmail());

        model.addAttribute("usuario", usuarioEncontrado);

        return "cv/editor";
    }
}
