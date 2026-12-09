package edu.altair.cv.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.altair.cv.models.Experiencia;

@Repository
public interface ExperienciaRepository extends JpaRepository<Experiencia, Long>{}