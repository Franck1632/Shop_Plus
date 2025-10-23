package model.exceptions;
/**
 * Excepción lanzada cuando un usuario no es válido o no existe.
 *
 * @author ShopPlus Team
 * @version 1.0
 */
public class UsuarioInvalidoException extends Exception {
    /**
     * Crea una nueva excepción con un mensaje descriptivo.
     *
     * @param mensaje Descripción del error
     */
    public UsuarioInvalidoException(String mensaje) {
        super(mensaje);
    }
}