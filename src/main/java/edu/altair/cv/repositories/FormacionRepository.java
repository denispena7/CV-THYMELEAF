package edu.altair.cv.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.altair.cv.models.Formacion;

/**
 * Repositorio para la entidad Formacion
 *
 * @author csi26-denis
 * @version 2026
 */
@Repository
public interface FormacionRepository extends JpaRepository<Formacion, Long>{

	/**
	 * Metodo para obtener las formaciones asociadas a un usuario
	 *
	 * @param idUsuario identificador del usuario
	 * @return lista de formaciones pertenecientes al usuario
	 */
	List<Formacion> findByUsuario_Id(Long idUsuario);}