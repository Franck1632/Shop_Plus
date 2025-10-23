package controller;

import model.*;
import model.exceptions.*;
import controller.loaders.ClienteCsv;
import controller.loaders.PedidoCsv;

import java.util.*;

/**
 * Control principal del sistema ShopPlus.
 * Gestiona las operaciones relacionadas con clientes, proveedores, administradores y pedidos.
 * Maneja la carga y guardado de usuarios y pedidos mediante CSV.
 * 
 * @author Franckarlos Barbosa
 * @version 1.0
 */
public class ControlShopPlus {
    public List<Usuario> usuarios;
    public List<Pedido> pedidos;

    private ClienteCsv clienteCsv;
    private PedidoCsv pedidoCsv;

    /**
     * Constructor que inicializa listas de usuarios y pedidos, y carga los CSV existentes.
     */
    public ControlShopPlus() {
        usuarios = new ArrayList<>();
        pedidos = new ArrayList<>();

        clienteCsv = new ClienteCsv(usuarios);
        pedidoCsv = new PedidoCsv(pedidos);

        usuarios = clienteCsv.cargarClientes("resources/Cliente.csv");
        pedidos = pedidoCsv.cargarPedidos("resources/Pedido.csv");
    }

    // ---------------- Métodos para validar o registrar ----------------

    public Cliente validarORegistrarCliente(String nombre,String email,String contra) throws UsuarioInvalidoException{
        for(Usuario u : usuarios){
            if(u instanceof Cliente c && c.getEmail().equals(email)){
                if(!c.getContrasena().equals(contra)) throw new UsuarioInvalidoException("Contraseña incorrecta.");
                return c;
            }
        }
        Cliente nuevo = new Cliente(nombre,email,contra);
        usuarios.add(nuevo);
        clienteCsv.guardarClientes("resources/Cliente.csv");
        return nuevo;
    }

    public Proveedor validarORegistrarProveedor(String nombre,String email,String contra) throws UsuarioInvalidoException{
        for(Usuario u : usuarios){
            if(u instanceof Proveedor p && p.getEmail().equals(email)){
                if(!p.getContrasena().equals(contra)) throw new UsuarioInvalidoException("Contraseña incorrecta.");
                return p;
            }
        }
        Proveedor nuevo = new Proveedor(nombre,email,contra);
        usuarios.add(nuevo);
        clienteCsv.guardarClientes("resources/Cliente.csv");
        return nuevo;
    }

    public Administrador validarORegistrarAdministrador(String nombre,String email,String contra) throws UsuarioInvalidoException{
        for(Usuario u : usuarios){
            if(u instanceof Administrador a && a.getEmail().equals(email)){
                if(!a.getContrasena().equals(contra)) throw new UsuarioInvalidoException("Contraseña incorrecta.");
                return a;
            }
        }
        Administrador nuevo = new Administrador(nombre,email,contra);
        usuarios.add(nuevo);
        clienteCsv.guardarClientes("resources/Cliente.csv");
        return nuevo;
    }

    // ---------------- Métodos auxiliares ----------------

    public int leerEntero(Scanner sc, String msg){
        int valor=-1;
        while(valor<0){
            try{
                System.out.print(msg);
                valor = Integer.parseInt(sc.nextLine());
                if(valor<0) System.out.println("Debe ser >=0");
            }catch(NumberFormatException e){
                System.out.println("Número inválido");
            }
        }
        return valor;
    }

    public double leerDouble(Scanner sc, String msg){
        double valor=-1;
        while(valor<0){
            try{
                System.out.print(msg);
                valor = Double.parseDouble(sc.nextLine());
                if(valor<0) System.out.println("Debe ser >=0");
            }catch(NumberFormatException e){
                System.out.println("Número inválido");
            }
        }
        return valor;
    }

    // ---------------- Pedidos ----------------

    public void agregarPedido(Pedido pedido){
        pedidos.add(pedido);
        pedidoCsv.guardarPedidos("resources/Pedido.csv");
    }

    public List<Pedido> getPedidos(){
        return pedidos;
    }

    // ---------------- Usuarios ----------------

    public List<Usuario> getUsuarios(){
        return usuarios;
    }

    public void guardarUsuarios(){
        clienteCsv.guardarClientes("resources/Cliente.csv");
    }
}
