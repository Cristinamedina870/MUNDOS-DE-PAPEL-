import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    
    // Catálogo inicial para demostrar funcionalidad
    private static List<Libro> inventario = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Inicialización de datos (Objetos Funcionales - FASE 2)
        inventario.add(new Libro("El Alquimista", "P. Coelho", "Novela", 14000.0, 15));
        inventario.add(new Libro("El Principito", "A. Saint-Exupéry", "Infantil", 52000.0, 3));
        inventario.add(new Libro("Mision en Paris", "A. Pérez-Reverte", "Novela", 72000.0, 0));
        
        boolean salir = false;

        System.out.println("📚 GESTIÓN DE LIBRERÍA 'MUNDOS DE PAPEL' 📚");
        System.out.println("DOCENTE: MII Ing. Arturo Rodriguez López");

        // Uso de Ciclo (while) para el menú interactivo
        while (!salir) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Consultar Stock (Condicional)");
            System.out.println("2. Simular Venta (Ciclo For/While)");
            System.out.println("3. Demo POO Avanzada (Herencia/Sobrecarga)");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            // Uso de Condicional para manejo de errores de entrada
            if (scanner.hasNextInt()) {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

                // Uso de Switch (switch en Java)
                switch (opcion) {
                    case 1:
                        consultarStock(scanner);
                        break;
                    case 2:
                        simularVenta(scanner);
                        break;
                    case 3:
                        demoPooAvanzada();
                        break;
                    case 4:
                        System.out.println("\n¡Gracias por usar el sistema de Mundos de Papel! 👋");
                        salir = true;
                        break;
                    default:
                        System.out.println("\n⚠️ Opción no válida. Intente de nuevo.");
                }
            } else {
                System.out.println("\n⚠️ Entrada no válida. Por favor, ingrese un número.");
                scanner.nextLine(); // Limpiar el buffer de entrada inválida
            }
        }
        scanner.close();
    }

    /**
     * FASE 1: Implementación de Condicional Avanzado
     */
    private static void consultarStock(Scanner scanner) {
        System.out.print("\nIngrese el título del libro: ");
        String titulo = scanner.nextLine().trim();
        boolean encontrado = false;

        // Uso de Ciclo (for) para buscar en el inventario
        for (Libro libro : inventario) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                encontrado = true;
                int stock = libro.getStock();
                System.out.println("\n✅ Libro: **" + libro.getTitulo() + "** | Precio: " + libro.getPrecio() + " COP.");
                
                // Condicional (if-else if-else) anidado
                if (stock > 5) {
                    System.out.println("📦 Stock: " + stock + " unidades. ¡Disponible para entrega inmediata!");
                } else if (stock > 0) {
                    System.out.println("🚨 Stock: " + stock + " unidades. ¡Pocas unidades! Realice el pedido rápidamente.");
                } else {
                    System.out.println("🚫 Stock: 0. ¡Agotado! Sugiera un libro similar.");
                }
                break;
            }
        }
        
        if (!encontrado) {
            System.out.println("❌ Libro '" + titulo + "' no encontrado en el catálogo.");
        }
    }

    /**
     * FASE 1: Implementación de Ciclo While
     */
    private static void simularVenta(Scanner scanner) {
        System.out.println("\n--- SIMULACIÓN DE VENTA ---");
        double totalVenta = 0.0;
        String titulo;

        // Ciclo do-while para múltiples ventas
        do {
            System.out.print("Ingrese el título del libro a vender o 'FIN' para terminar: ");
            titulo = scanner.nextLine().trim();

            if (!titulo.equalsIgnoreCase("FIN")) {
                Libro libroSeleccionado = null;
                for (Libro libro : inventario) { // Uso de ciclo for para buscar
                    if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                        libroSeleccionado = libro;
                        break;
                    }
                }

                if (libroSeleccionado != null) {
                    System.out.print("Cantidad a vender: ");
                    if (scanner.hasNextInt()) {
                        int cantidad = scanner.nextInt();
                        scanner.nextLine(); // Consumir salto
                        
                        double subtotal = libroSeleccionado.vender(cantidad);
                        totalVenta += subtotal;
                    } else {
                        System.out.println("⚠️ Entrada de cantidad inválida.");
                        scanner.nextLine(); // Limpiar el buffer
                    }
                } else {
                    System.out.println("❌ Libro no encontrado. Intente de nuevo.");
                }
            }
        } while (!titulo.equalsIgnoreCase("FIN"));

        // Condicional final
        if (totalVenta > 0) {
            System.out.println("\n✅ Venta finalizada. Total a pagar: **" + totalVenta + " COP**.");
        } else {
            System.out.println("\nVenta cancelada.");
        }
    }

    /**
     * FASE 3: Demostración de Herencia, Abstracción y Sobrecarga
     */
    private static void demoPooAvanzada() {
        System.out.println("\n--- DEMOSTRACIÓN DE POO AVANZADA (FASE 3) ---");

        // 1. Instanciación de Objetos (FASE 2)
        LibroTapaDura hpLibro = new LibroTapaDura("LTD001", 30000.0, 850);
        MaterialEscolar esfero = new MaterialEscolar("ME005", 5000.0, "Esfero");

        // 2. Uso de Polimorfismo y Métodos Abstractos
        ArticuloLibreria[] articulos = {hpLibro, esfero};
        
        System.out.println("\n** Artículos en el Inventario Avanzado **");
        for (ArticuloLibreria articulo : articulos) {
            articulo.mostrarInfoBase();
            System.out.println("Impuesto (Método Abstracto): " + articulo.calcularImpuesto() + " COP");
            if (articulo instanceof LibroTapaDura) {
                ((LibroTapaDura) articulo).mostrarDetalleArticulo();
            } else if (articulo instanceof MaterialEscolar) {
                ((MaterialEscolar) articulo).mostrarDetalleArticulo();
            }
            System.out.println("----------------------------------------");
        }
        
        // 3. Demostración de Sobrecarga de Métodos
        System.out.println("\n** Demostración de Sobrecarga de Métodos **");
        double precioRegular = hpLibro.calcularPrecioFinal();
        double precioConDesc = hpLibro.calcularPrecioFinal(15.0); // Sobrecargado

        System.out.println("Precio final de Libro Tapa Dura (sin descuento): " + precioRegular + " COP");
        System.out.println("Precio final de Libro Tapa Dura (con 15% de descuento): " + precioConDesc + " COP");
        
        // 4. Demostración de Encapsulamiento (FASE 2)
        System.out.println("\n** Demostración de Encapsulamiento (FASE 2) **");
        Libro principito = inventario.get(1);
        System.out.println("Precio original de " + principito.getTitulo() + ": " + principito.getPrecio() + " COP");
        principito.setPrecio(50000.0); // Uso del Setter
        System.out.println("Nuevo precio de " + principito.getTitulo() + " (Getter): " + principito.getPrecio() + " COP");
    }
}