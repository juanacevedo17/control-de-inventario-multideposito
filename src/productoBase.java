import java.time.LocalDate;

public abstract class productoBase {
    // Atributos
    protected String nombre;
    protected double precio;
    protected int cantidad;
    protected LocalDate fechaIngreso;

    // Constructor
    public productoBase(String nombre,double precio, int cantidad, LocalDate fechaIngreso) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
        this.fechaIngreso = fechaIngreso;
    }
    


}
