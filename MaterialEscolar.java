// Archivo: MaterialEscolar.java
public class MaterialEscolar extends ArticuloLibreria { // Uso de Herencia

    private String tipo;

    public MaterialEscolar(String codigo, double costo, String tipo) {
        super(codigo, costo); // Uso de super en constructor
        this.tipo = tipo;
    }

    // Implementación del método abstracto
    @Override
    public double calcularImpuesto() {
        // Impuesto del 19% para material escolar no esencial
        return 0.19 * calcularPrecioVentaBase();
    }

    public void mostrarDetalleArticulo() {
        mostrarInfoBase();
        System.out.println("Tipo: Material Escolar (" + tipo + ")");
        System.out.println("Precio Final: " + (calcularPrecioVentaBase() + calcularImpuesto()) + " COP");
    }
}