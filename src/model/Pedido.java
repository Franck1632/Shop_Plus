package model;

import java.io.Serializable;

/**
 * Representa un pedido realizado por un cliente.
 * Contiene información de producto, cantidad, precio y estado de entrega.
 * Implementa Serializable para permitir persistencia.
 * 
 * @author Franckarlos Barbosa
 * @version 1.0
 */
public class Pedido implements Serializable {
    private String idPedido;
    private String nombreCliente;
    private String producto;
    private int cantidad;
    private double precioTotal;
    private boolean entregado;

    /**
     * Constructor de pedido.
     * 
     * @param idPedido ID único del pedido
     * @param nombreCliente Nombre del cliente
     * @param producto Producto solicitado
     * @param cantidad Cantidad del producto
     * @param precioTotal Precio total del pedido
     */
    public Pedido(String idPedido,String nombreCliente,String producto,int cantidad,double precioTotal){
        this.idPedido=idPedido;
        this.nombreCliente=nombreCliente;
        this.producto=producto;
        this.cantidad=cantidad;
        this.precioTotal=precioTotal;
        this.entregado=false;
    }

    public String getIdPedido(){return idPedido;}
    public String getNombreCliente(){return nombreCliente;}
    public String getProducto(){return producto;}
    public int getCantidad(){return cantidad;}
    public double getPrecioTotal(){return precioTotal;}
    public boolean isEntregado(){return entregado;}
    public void setEntregado(boolean e){entregado=e;}

    @Override
    public String toString(){
        return idPedido+","+nombreCliente+","+producto+","+cantidad+","+precioTotal+","+entregado;
    }
}
