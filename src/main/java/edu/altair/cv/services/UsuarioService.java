package edu.altair.cv.services;

import org.springframework.stereotype.Service;

import edu.altair.cv.models.Usuario;
import edu.altair.cv.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService
{
	private final UsuarioRepository userRepo;
	
    public Usuario buscarPorEmail(String email) {

        return userRepo.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("Usuario no encontrado")
                );
    }
}
