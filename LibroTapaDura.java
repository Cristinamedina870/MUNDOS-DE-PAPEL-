// Archivo: LibroTapaDura.java
public class LibroTapaDura extends ArticuloLibreria { // Uso de Herencia

    private int pesoGramos;

    public LibroTapaDura(String codigo, double costo, int pesoGramos) {
        super(codigo, costo); // Uso de super en constructor
        this.pesoGramos = pesoGramos;
    }

    // Implementación del método abstracto (Polimorfismo)
    @Override
    public double calcularImpuesto() {
        // Impuesto especial del 5% para libros de mayor valor/peso
        return 0.05 * calcularPrecioVentaBase(); 
    }

    // Sobrecarga de método (Mismo nombre, diferente número de parámetros)
    public double calcularPrecioFinal(double descuentoPorcentaje) {
        double precioBase = calcularPrecioFinal();
        return precioBase * (1.0 - descuentoPorcentaje / 100.0);
    }
    
    // Método base para obtener el precio final sin descuento
    public double calcularPrecioFinal() {
        double precioVenta = super.calcularPrecioVentaBase() * 1.15; // Ajuste por tapa dura (Uso de super en método)
        return precioVenta + calcularImpuesto();
    }

    public void mostrarDetalleArticulo() {
        mostrarInfoBase();
        System.out.println("Tipo: Libro Tapa Dura | Peso: " + pesoGramos + "g");
        System.out.println("Precio Final: " + calcularPrecioFinal() + " COP");
    }
}