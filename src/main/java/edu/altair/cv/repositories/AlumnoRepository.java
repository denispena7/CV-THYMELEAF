package edu.altair.cv.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.altair.cv.models.Usuario;

@Repository
public interface AlumnoRepository extends JpaRepository<Usuario, Long> 
{

}
