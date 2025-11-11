// Archivo: ArticuloLibreria.java
// Clase abstracta con al menos un método abstracto
public abstract class ArticuloLibreria {
    
    // protected: accesible por las subclases (LibroTapaDura, MaterialEscolar)
    protected String codigo;
    private double costo;
    private final double MARGEN_GANANCIA = 1.30;

    // Constructor
    public ArticuloLibreria(String codigo, double costo) {
        this.codigo = codigo;
        this.costo = costo;
    }
    
    // Método para calcular el precio de venta base (Uso de 'super' en subclases)
    public double calcularPrecioVentaBase() {
        return this.costo * MARGEN_GANANCIA;
    }

    // Método abstracto: OBLIGA a las subclases a implementarlo
    public abstract double calcularImpuesto();

    // Método común para mostrar información
    public void mostrarInfoBase() {
        System.out.println("Código: " + codigo + " | Costo Base: " + costo);
    }
}