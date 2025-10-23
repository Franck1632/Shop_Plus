package model;

import java.util.List;
import controller.ControlShopPlus;
import model.exceptions.ProductoNoEncontradoException;

/**
 * Representa un proveedor en el sistema ShopPlus.
 * Los proveedores pueden ver pedidos pendientes y confirmar entregas.
 * 
 * @author Franckarlos Barbosa
 * @version 1.0
 */
public class Proveedor extends Usuario {
    
    /**
     * Constructor de proveedor.
     * 
     * @param nombre Nombre del proveedor
     * @param email Email del proveedor
     * @param contrasena Contraseña del proveedor
     */
    public Proveedor(String nombre,String email,String contrasena){
        super(nombre,email,contrasena);
    }

    @Override
    public String getTipo(){
        return "Proveedor";
    }

    /**
     * Muestra los pedidos pendientes de entrega.
     * 
     * @param control ControlShopPlus para acceder a la lista de pedidos
     */
    public void verPedidosPendientes(ControlShopPlus control){
        List<Pedido> pendientes = control.getPedidos();
        pendientes.stream().filter(p -> !p.isEntregado()).forEach(System.out::println);
    }

    /**
     * Confirma la entrega de un pedido según su ID.
     * 
     * @param id ID del pedido
     * @param control ControlShopPlus para actualizar el pedido
     * @throws ProductoNoEncontradoException Si el pedido no existe
     */
    public void confirmarEntrega(String id, ControlShopPlus control) throws ProductoNoEncontradoException {
        List<Pedido> pedidos = control.getPedidos();
        Pedido pedido = pedidos.stream().filter(p -> p.getIdPedido().equals(id)).findFirst().orElse(null);
        if(pedido==null) throw new ProductoNoEncontradoException("Pedido no encontrado: "+id);
        if(pedido.isEntregado()){
            System.out.println("Pedido ya fue entregado.");
        }else{
            pedido.setEntregado(true);
            System.out.println("Entrega confirmada: "+id);
            control.getPedidos(); // Guardado de CSV implícito
        }
    }
}
