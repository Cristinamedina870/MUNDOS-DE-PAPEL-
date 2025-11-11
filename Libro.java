public class Libro {
    // Atributos privados para encapsulamiento
    private String titulo;
    private String autor;
    private String genero;
    private double precio;
    private int stock;

    // Constructor
    public Libro(String titulo, String autor, String genero, double precio, int stock) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.precio = precio;
        this.stock = stock;
    }

    // Métodos Getters (public)
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getGenero() {
        return genero;
    }

    public double getPrecio() {
        return precio;
    }
    
    public int getStock() {
        return stock;
    }

    // Métodos Setters (public) para modificar con validación
    public void setPrecio(double nuevoPrecio) {
        if (nuevoPrecio > 0) {
            this.precio = nuevoPrecio;
            System.out.println("✅ Precio de " + this.titulo + " actualizado a " + nuevoPrecio + " COP.");
        } else {
            System.out.println("❌ Error: El precio debe ser positivo.");
        }
    }

    // Método de negocio
    public double vender(int cantidad) {
        if (this.stock >= cantidad) {
            this.stock -= cantidad;
            System.out.println("Venta realizada: " + cantidad + " unidades de '" + titulo + "'. Stock restante: " + stock + ".");
            return cantidad * this.precio;
        } else {
            System.out.println("❌ No hay suficiente stock. Disponible: " + this.stock);
            return 0.0;
        }
    }

    public void mostrarDetalles() {
        System.out.println("--- Detalles del Libro ---");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Género: " + genero);
        System.out.println("Precio: " + precio + " COP");
        System.out.println("Stock: " + stock + " unidades");
    }
}