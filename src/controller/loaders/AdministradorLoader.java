package controller.loaders;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import model.Administrador;
/**
 * Clase responsable de cargar administradores desde un archivo CSV.
 * Proporciona métodos para leer datos de administradores y convertirlos en objetos.
 *
 * @author ShopPlus Team
 * @version 1.0
 * @since 2024
 * @see Administrador
 */
public class AdministradorLoader {
    /**
     * Carga una lista de administradores desde un archivo CSV.
     * El archivo debe tener el formato: nombre,email,contraseña
     *
     * @param rutaCsv Ruta del archivo CSV a cargar
     * @return Lista de objetos Administrador cargados desde el CSV
     * @throws Exception Si ocurre un error durante la lectura del archivo
     */
    public static List<Administrador> cargarAdministradores(String rutaCsv) {
        List<Administrador> administradores = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaCsv))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                String nombre = datos[0];
                String email = datos[1];
                String contrasenia = datos[2];
                Administrador admin = new Administrador(nombre, email, contrasenia);
                administradores.add(admin);
            }
        } catch (Exception e) {
            System.out.println("Error leyendo CSV: " + e.getMessage());
        }
        return administradores;
    }
}