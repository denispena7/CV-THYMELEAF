package edu.altair.cv.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import edu.altair.cv.models.Usuario;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LoginController
{
    @GetMapping("/login")
    public String mostrarLogin(Model model) 
    {
        model.addAttribute("usuario", new Usuario());

        return "login";
    }
}
