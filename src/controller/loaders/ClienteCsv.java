package controller.loaders;

import java.io.*;
import java.util.*;
import model.*;

/**
 * Clase para cargar y guardar usuarios (clientes, proveedores, administradores) en CSV.
 * Permite persistencia simple de usuarios.
 * 
 * @author Franckarlos Barbosa
 * @version 1.0
 */
public class ClienteCsv {
    private List<Usuario> clientes;

    public ClienteCsv(List<Usuario> clientes){
        this.clientes=clientes;
    }

    public void guardarClientes(String ruta){
        try(PrintWriter pw = new PrintWriter(new FileWriter(ruta))){
            for(Usuario u: clientes){
                pw.println(u.getNombre()+","+u.getEmail()+","+u.getContrasena()+","+u.getTipo());
            }
        }catch(IOException e){e.printStackTrace();}
    }

    public List<Usuario> cargarClientes(String ruta){
        List<Usuario> lista = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;
            while((linea=br.readLine())!=null){
                String[] parts = linea.split(",");
                switch(parts[3]){
                    case "Cliente": lista.add(new Cliente(parts[0],parts[1],parts[2])); break;
                    case "Proveedor": lista.add(new Proveedor(parts[0],parts[1],parts[2])); break;
                    case "Administrador": lista.add(new Administrador(parts[0],parts[1],parts[2])); break;
                }
            }
        }catch(IOException e){ /* Puede no existir al inicio */ }
        return lista;
    }
}
