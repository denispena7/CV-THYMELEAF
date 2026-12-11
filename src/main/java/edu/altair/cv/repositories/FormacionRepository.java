package edu.altair.cv.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.altair.cv.models.Formacion;

@Repository
public interface FormacionRepository extends JpaRepository<Formacion, Long>{

	List<Formacion> findByAlumno_IdAlumno(Long idAlumno);}