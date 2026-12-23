package edu.altair.cv.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.altair.cv.models.Experiencia;

/**
 * Repositorio para la entidad Experiencia
 *
 * @author csi26-denis
 * @version 2026
 */
@Repository
public interface ExperienciaRepository extends JpaRepository<Experiencia, Long>
{
	/**
	 * Metodo para obtener las experiencias asociadas a un usuario
	 *
	 * @param iUsuario identificador del usuario
	 * @return lista de experiencias pertenecientes al usuario
	 */
	List<Experiencia> findByUsuario_Id(Long iUsuario);
}