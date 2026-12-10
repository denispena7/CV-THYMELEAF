package edu.altair.cv.exceptions;

/**
 *  Excepcion que indica que un usuario no existe
 *  @author csi26-denis
 *  @version 2026
 */
public class EntityNotFoundException extends RuntimeException
{
	private static final long serialVersionUID = 1L;
	
	/**
	 * Indica que un elemento no existe
	 * @param mensaje es el mensaje a mostrar
	 */
	public EntityNotFoundException(String mensaje) 
	{
        super(mensaje);
    }
}
