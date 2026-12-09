package edu.altair.cv.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.altair.cv.models.Aptitud;

@Repository
public interface AptitudRepository extends JpaRepository<Aptitud, Long>{}
