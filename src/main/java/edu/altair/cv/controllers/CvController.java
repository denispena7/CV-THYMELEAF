package edu.altair.cv.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import edu.altair.cv.models.Usuario;

@Controller
public class CvController
{
    @GetMapping("/cv")
    public String mostrarEditor(Usuario usuario, Model model) 
    {
    		model.addAttribute("usuario", usuario);
        return "cv/editor";
    }
}