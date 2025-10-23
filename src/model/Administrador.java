package model;

import java.util.List;
import controller.ControlShopPlus;

/**
 * Representa un administrador en ShopPlus.
 * Puede eliminar clientes, proveedores y productos.
 * 
 * @author Franckarlos Barbosa
 * @version 1.0
 */
public class Administrador extends Usuario {
    
    /**
     * Constructor de administrador.
     * 
     * @param nombre Nombre del administrador
     * @param email Email del administrador
     * @param contrasena Contraseña del administrador
     */
    public Administrador(String nombre,String email,String contrasena){
        super(nombre,email,contrasena);
    }

    @Override
    public String getTipo(){
        return "Administrador";
    }

    /**
     * Elimina un cliente del sistema.
     * 
     * @param control ControlShopPlus para acceder a la lista de usuarios
     * @param email Email del cliente a eliminar
     */
    public void eliminarCliente(ControlShopPlus control,String email){
        List<Usuario> usuarios = control.getUsuarios();
        usuarios.removeIf(u -> u instanceof Cliente && u.getEmail().equals(email));
        control.guardarUsuarios();
        System.out.println("Cliente eliminado si existía.");
    }

    /**
     * Elimina un proveedor del sistema.
     * 
     * @param control ControlShopPlus para acceder a la lista de usuarios
     * @param email Email del proveedor a eliminar
     */
    public void eliminarProveedor(ControlShopPlus control,String email){
        List<Usuario> usuarios = control.getUsuarios();
        usuarios.removeIf(u -> u instanceof Proveedor && u.getEmail().equals(email));
        control.guardarUsuarios();
        System.out.println("Proveedor eliminado si existía.");
    }

    /**
     * Simula la eliminación de un producto del sistema.
     * 
     * @param nombreProducto Nombre del producto a eliminar
     */
    public void eliminarProducto(String nombreProducto){
        System.out.println("Producto eliminado: "+nombreProducto);
    }
}
