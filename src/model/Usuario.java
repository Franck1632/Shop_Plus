package model;
/**
 * Clase abstracta base que representa un usuario del sistema ShopPlus.
 * Contiene los atributos y métodos comunes para Cliente, Proveedor y Administrador.
 *
 * NOTA: Incluye BOTH getContra() y getContrasena() como alias para compatibilidad
 * con código antiguo que pueda usar cualquiera de los dos nombres.
 *
 * @author ShopPlus Team
 * @version 1.0
 */
public abstract class Usuario {
    protected String nombre;
    protected String email;
    protected String contrasena; // nombre consistente: contrasena
    /**
     * Constructor de la clase Usuario.
     *
     * @param nombre     Nombre del usuario
     * @param email      Correo electrónico del usuario
     * @param contrasena Contraseña del usuario
     */
    public Usuario(String nombre, String email, String contrasena) {
        this.nombre = nombre;
        this.email = email;
        this.contrasena = contrasena;
    }
    /**
     * Obtiene el nombre del usuario.
     *
     * @return Nombre del usuario
     */
    public String getNombre() {
        return nombre;
    }
    /**
     * Obtiene el email del usuario.
     *
     * @return Email del usuario
     */
    public String getEmail() {
        return email;
    }
    /**
     * Getter canónico para la contraseña.
     * @return contraseña
     */
    public String getContrasena() {
        return contrasena;
    }
    /**
     * Alias por compatibilidad: devuelve la contraseña.
     * Muchos archivos usan getContra() — este método evita errores.
     * @return contraseña
     */
    public String getContra() {
        return getContrasena();
    }
    /**
     * Método abstracto que devuelve el tipo de usuario.
     *
     * @return tipo de usuario (Cliente, Proveedor o Administrador)
     */
    public abstract String getTipo();
    /**
     * Representación en String del usuario.
     *
     * @return String con la información del usuario
     */
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Email: " + email + ", Tipo: " + getTipo();
    }
}