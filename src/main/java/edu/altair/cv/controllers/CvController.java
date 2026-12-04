package edu.altair.cv.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import edu.altair.cv.repositories.AlumnoRepository;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class CvController
{
	private final AlumnoRepository repo;
	
	@GetMapping("/")
	public String mostrarInicio(Model model)
	{
	//	model.addAttribute("totalCv", repo.count());
		return "login";
	}
}