package model.exceptions;
/**
 * Excepción lanzada cuando un producto no se encuentra en el sistema.
 *
 * @author ShopPlus Team
 * @version 1.0
 */
public class ProductoNoEncontradoException extends Exception {
    /**
     * Crea una nueva excepción con un mensaje descriptivo.
     *
     * @param mensaje Descripción del error
     */
    public ProductoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}