package edu.altair.cv.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.altair.cv.models.Aptitud;

@Repository
public interface AptitudRepository extends JpaRepository<Aptitud, Long>{

	List<Aptitud> findByAlumno_IdAlumno(Long idAlumno);}
