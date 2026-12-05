package edu.altair.cv;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import edu.altair.cv.models.Usuario;
import edu.altair.cv.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner 
{
    private final UsuarioRepository userRepo;
    private final PasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    @Override
    public void run(String... args) {
        cargarUsuarioPrueba();
    }

    private void cargarUsuarioPrueba() {
        if (userRepo.count() > 0) return;

        Usuario user = new Usuario(
        		null,
        		"Denis",
        		"Peña",
        		"12345678A",
        		"685321489",
        		"denis@gmail.com",
        		passwordEncoder.encode("hola123"));

        userRepo.save(user);
    }
}
