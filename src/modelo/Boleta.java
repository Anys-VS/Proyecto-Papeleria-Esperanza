
package modelo;

/**
 *
 * @author DxJtR
 */
public class Boleta {
    
    private int codBoleta,total;

    public Boleta() {
    }

    public Boleta(int codBoleta, int total) {
        this.codBoleta = codBoleta;
        this.total = total;
    }

    public int getCodBoleta() {
        return codBoleta;
    }

    public void setCodBoleta(int codBoleta) {
        this.codBoleta = codBoleta;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Boleta{" + "codBoleta=" + codBoleta + ", total=" + total + '}';
    }
    
    
    
}
