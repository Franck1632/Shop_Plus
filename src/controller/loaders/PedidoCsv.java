package controller.loaders;

import java.io.*;
import java.util.*;
import model.Pedido;

/**
 * Clase para guardar y cargar pedidos en formato CSV.
 * Permite persistencia de pedidos entre sesiones.
 * 
 * @author Franckarlos Barbosa
 * @version 1.0
 */
public class PedidoCsv {
    private List<Pedido> pedidos;

    public PedidoCsv(List<Pedido> pedidos){
        this.pedidos=pedidos;
    }

    public void guardarPedidos(String ruta){
        try(PrintWriter pw = new PrintWriter(new FileWriter(ruta))){
            for(Pedido p: pedidos) pw.println(p);
        }catch(IOException e){e.printStackTrace();}
    }

    public List<Pedido> cargarPedidos(String ruta){
        List<Pedido> lista = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;
            while((linea=br.readLine())!=null){
                String[] parts = linea.split(",");
                Pedido p = new Pedido(parts[0],parts[1],parts[2],
                        Integer.parseInt(parts[3]),Double.parseDouble(parts[4]));
                if(Boolean.parseBoolean(parts[5])) p.setEntregado(true);
                lista.add(p);
            }
        }catch(IOException e){ /* Puede no existir al inicio */ }
        return lista;
    }
}
