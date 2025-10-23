package view;

import java.util.Scanner;
import controller.ControlShopPlus;
import model.*;
import model.exceptions.*;

/**
 * Punto de entrada principal de la aplicación ShopPlus.
 * Proporciona la interfaz de usuario por consola para los diferentes tipos de usuarios.
 * Maneja clientes, proveedores y administradores, incluyendo la realización y entrega de pedidos.
 * 
 * @author Franckarlos Barbosa
 * @version 1.0

 */
public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ControlShopPlus control = new ControlShopPlus();

        System.out.println("=== ShopPlus ===");
        System.out.println("1. Cliente\n2. Proveedor\n3. Administrador");
        String tipo = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contra = scanner.nextLine();

        try {
            switch (tipo) {
                case "1":
                    Cliente c = control.validarORegistrarCliente(nombre,email,contra);
                    String opcionC;
                    do {
                        System.out.println("1. Realizar pedido\n2. Ver pedidos\n3. Salir");
                        opcionC = scanner.nextLine();
                        switch (opcionC) {
                            case "1":
                                System.out.print("Producto: ");
                                String producto = scanner.nextLine();
                                int cant = control.leerEntero(scanner,"Cantidad: ");
                                double precio = control.leerDouble(scanner,"Precio unitario: ");
                                c.realizarPedido(producto, cant, precio, control);
                                break;
                            case "2":
                                c.verPedidos();
                                break;
                        }
                    } while (!"3".equals(opcionC));
                    break;
                case "2":
                    Proveedor p = control.validarORegistrarProveedor(nombre,email,contra);
                    String opcionP;
                    do {
                        System.out.println("1. Ver pedidos pendientes\n2. Confirmar entrega\n3. Salir");
                        opcionP = scanner.nextLine();
                        switch (opcionP) {
                            case "1":
                                p.verPedidosPendientes(control);
                                break;
                            case "2":
                                System.out.print("ID pedido: ");
                                String id = scanner.nextLine();
                                p.confirmarEntrega(id, control);
                                break;
                        }
                    } while (!"3".equals(opcionP));
                    break;
                case "3":
                    Administrador a = control.validarORegistrarAdministrador(nombre,email,contra);
                    String opcionA;
                    do {
                        System.out.println("1. Eliminar cliente\n2. Eliminar proveedor\n3. Eliminar producto\n4. Salir");
                        opcionA = scanner.nextLine();
                        switch (opcionA) {
                            case "1":
                                System.out.print("Email del cliente: ");
                                String emailCliente = scanner.nextLine();
                                a.eliminarCliente(control, emailCliente);
                                break;
                            case "2":
                                System.out.print("Email del proveedor: ");
                                String emailProveedor = scanner.nextLine();
                                a.eliminarProveedor(control, emailProveedor);
                                break;
                            case "3":
                                System.out.print("Nombre del producto: ");
                                String nombreProd = scanner.nextLine();
                                a.eliminarProducto(nombreProd);
                                break;
                        }
                    } while (!"4".equals(opcionA));
                    break;
                default:
                    throw new UsuarioInvalidoException("Tipo de usuario no válido.");
            }
        } catch (UsuarioInvalidoException | ProductoNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}
