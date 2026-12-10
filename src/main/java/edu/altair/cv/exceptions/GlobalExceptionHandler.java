package edu.altair.cv.exceptions;

import java.net.URI;
import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 *  Centralizacion de excepciones
 *  @author csi26-denis
 *  @version 2026
 */

@ControllerAdvice
public class GlobalExceptionHandler
{
	/**
	 * Manejo de error 404 - Entidad no encontrada
	 * @param ex es la excepcion a tratar
	 * @return Respuesta formateada indicando el error
	 */
	
	 @ExceptionHandler(EntityNotFoundException.class)
	 public ProblemDetail manejarEntityNoEncontrado(EntityNotFoundException ex) {
		 
		 ProblemDetail problem = ProblemDetail.forStatusAndDetail(
			 HttpStatus.NOT_FOUND,
			 ex.getMessage()
		 );
		 
		 problem.setTitle("Entidad No Encontrada");
		 problem.setType(URI.create("https://api.crm.altair.edu/errors/not-found"));
		 problem.setProperty("timestamp", Instant.now());
		 return problem;
	 }
}
