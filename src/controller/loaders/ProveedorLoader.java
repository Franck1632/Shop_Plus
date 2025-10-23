package controller.loaders;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import model.Proveedor;
/**
 * Clase responsable de cargar proveedores desde un archivo CSV.
 *
 * @author ShopPlus Team
 * @version 1.0
 * @see Proveedor
 */
public class ProveedorLoader {
    /**
     * Carga una lista de proveedores desde un archivo CSV.
     * El archivo debe tener el formato: nombre,email,contraseña
     *
     * @param rutaCsv Ruta del archivo CSV a cargar
     * @return Lista de objetos Proveedor cargados desde el CSV
     */
    public static List<Proveedor> cargarProveedores(String rutaCsv) {
        List<Proveedor> proveedores = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaCsv))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                String nombre = datos[0];
                String email = datos[1];
                String contrasenia = datos[2];
                Proveedor admin2 = new Proveedor(nombre, email, contrasenia);
                proveedores.add(admin2);
            }
        } catch (Exception e) {
            System.out.println("Error leyendo CSV: " + e.getMessage());
        }
        return proveedores;
    }
}