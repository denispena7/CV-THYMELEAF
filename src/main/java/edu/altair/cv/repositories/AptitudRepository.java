package edu.altair.cv.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.altair.cv.models.Aptitud;

/**
 * Repositorio para la entidad Aptitud
 *
 * @author csi26-denis
 * @version 2026
 */
@Repository
public interface AptitudRepository extends JpaRepository<Aptitud, Long> {

    /**
     * Metodo para obtener las aptitudes asociadas a un usuario
     *
     * @param idUsuario es el identificador del usuario
     * @return lista de aptitudes pertenecientes al usuario
     */
    List<Aptitud> findByUsuario_Id(Long idUsuario);
}
