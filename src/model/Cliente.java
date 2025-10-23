package model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import controller.ControlShopPlus;

/**
 * Representa un cliente del sistema ShopPlus.
 * Los clientes pueden realizar pedidos y consultar sus propios pedidos.
 * 
 * @author Franckarlos Barbosa
 * @version 1.0
 */
public class Cliente extends Usuario {
    private List<Pedido> pedidos;

    /**
     * Constructor para crear un cliente.
     * 
     * @param nombre Nombre del cliente
     * @param email Email del cliente
     * @param contrasena Contraseña del cliente
     */
    public Cliente(String nombre, String email, String contrasena){
        super(nombre,email,contrasena);
        pedidos = new ArrayList<>();
    }

    @Override
    public String getTipo(){
        return "Cliente";
    }

    /**
     * Realiza un pedido, lo agrega a la lista del cliente y al sistema.
     * 
     * @param producto Nombre del producto
     * @param cantidad Cantidad del producto
     * @param precio Precio unitario del producto
     * @param control ControlShopPlus para registrar el pedido en el sistema
     */
    public void realizarPedido(String producto,int cantidad,double precio, ControlShopPlus control){
        String id = UUID.randomUUID().toString();
        Pedido pedido = new Pedido(id,this.nombre,producto,cantidad,cantidad*precio);
        pedidos.add(pedido);
        control.agregarPedido(pedido);
        System.out.println("Pedido realizado con ID: "+id);
    }

    /**
     * Muestra todos los pedidos realizados por el cliente.
     */
    public void verPedidos(){
        if(pedidos.isEmpty()){
            System.out.println("No tienes pedidos.");
        }else{
            pedidos.forEach(System.out::println);
        }
    }
}
