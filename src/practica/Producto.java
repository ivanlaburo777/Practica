
package practica;

public class Producto 
{
    private String nombre;
    private float precio;
    private int stock;

    public Producto(String nombre, float precio, int stock) 
    {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public float getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    public void setPrecio(float precio) 
    {
        this.precio = precio;
    }

    public void setStock(int stock)
    {
        this.stock = stock;
    }
    
    public String imprimirDatos()
    {
       String retorno = ("Nombre: " + nombre + "\nPrecio: " + precio + "\nStock: " + stock);
       return retorno;
    }
    
    
    
    
}
