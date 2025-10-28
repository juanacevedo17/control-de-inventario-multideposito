import java.time.LocalDate;

public class productoImportado extends productoBase {
    // Atributos
    private double impuestoImportacion;

    // Constructor
    public productoImportado(String nombre, double precio, int cantidad, LocalDate fechaIngreso, String paisOrigen, double impuestoImportacion) {
        super(nombre, precio, cantidad, fechaIngreso);
        this.impuestoImportacion = impuestoImportacion;
    }


    // Método para calcular el precio total con impuesto de importación del 5%
    public double calcularPrecioTotal() {
        double impuesto = this.precio * 0.05;
        return (this.precio + impuesto) * this.cantidad;
    }
    
}
