package model;

/**
 * Representa un producto del sistema ShopPlus.
 * Contiene ID, nombre y precio.
 * 
 * @author Franckarlos Barbosa
 * @version 1.0
 */
public class Producto {
    private String Id;
    private String Nombre;
    private double Precio;

    public Producto(String id, String nombre, double precio){
        Id = id;
        Nombre = nombre;
        Precio = precio;
    }

    public String getId(){return Id;}
    public void setId(String id){Id=id;}
    public String getNombre(){return Nombre;}
    public void setNombre(String nombre){Nombre=nombre;}
    public double getPrecio(){return Precio;}
    public void setPrecio(double precio){Precio=precio;}
}
