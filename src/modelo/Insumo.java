
package modelo;

/**
 *
 * @author DxJtR
 */
public class Insumo {
    
    private String nombre;
    private int idInsumo,precio,stock;

    public Insumo() {
    }

    public Insumo(String nombre, int idInsumo, int precio, int stock) {
        this.nombre = nombre;
        this.idInsumo = idInsumo;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdInsumo() {
        return idInsumo;
    }

    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Insumo{" + "nombre=" + nombre + ", idInsumo=" + idInsumo + ", precio=" + precio + ", stock=" + stock + '}';
    }
    
    
   
}
