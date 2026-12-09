package edu.altair.cv.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.altair.cv.models.Formacion;

@Repository
public interface FormacionRepository extends JpaRepository<Formacion, Long>{}