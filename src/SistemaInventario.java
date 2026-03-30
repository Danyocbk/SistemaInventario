import java.util.ArrayList;

/**
 * ACTIVIDAD FORMATIVA 4: PROYECTO FINAL - SISTEMA DE GESTIÓN DE INVENTARIOS
 * Estudiante: Daniel Alejandro Sixtos Suárez
 */

// 1. INTERFAZ: Define un comportamiento común para productos que pueden tener descuento.
// Esto aplica el concepto de "especificar métodos a implementar".
interface Promocionable {
    void aplicarDescuento(double porcentaje);
}

// 2. CLASE ABSTRACTA: Define la base de todos los productos. 
// No se puede instanciar directamente (cumple con el requisito de clase abstracta).
abstract class Producto {
    protected String nombre;
    protected double precio;
    protected int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // MÉTODO ABSTRACTO: Cada subclase decidirá cómo mostrar sus propios detalles (Polimorfismo).
    public abstract void mostrarDetalles();
}

// 3. SUBCLASES: Demuestran la HERENCIA y especialización del comportamiento.

// Clase Electrónico: Hereda de Producto e implementa la interfaz Promocionable.
class Electronico extends Producto implements Promocionable {
    private int mesesGarantia;

    public Electronico(String nombre, double precio, int stock, int mesesGarantia) {
        super(nombre, precio, stock); // Llama al constructor de la clase padre (Producto)
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[ELECTRÓNICO] " + nombre + " | Precio: $" + precio + 
                           " | Stock: " + stock + " | Garantía: " + mesesGarantia + " meses.");
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        this.precio -= (this.precio * (porcentaje / 100));
        System.out.println("   -> ¡Oferta! Nuevo precio para " + nombre + ": $" + precio);
    }
}

// Clase Alimento: Hereda de Producto.
class Alimento extends Producto {
    private String fechaCaducidad;

    public Alimento(String nombre, double precio, int stock, String fechaCaducidad) {
        super(nombre, precio, stock);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[ALIMENTO]    " + nombre + " | Precio: $" + precio + 
                           " | Stock: " + stock + " | Caduca: " + fechaCaducidad);
    }
}

// Clase Ropa: Otra subclase para demostrar más variedad.
class Ropa extends Producto implements Promocionable {
    private String talla;

    public Ropa(String nombre, double precio, int stock, String talla) {
        super(nombre, precio, stock);
        this.talla = talla;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[ROPA]        " + nombre + " | Precio: $" + precio + 
                           " | Stock: " + stock + " | Talla: " + talla);
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        this.precio -= (this.precio * (porcentaje / 100));
        System.out.println("   -> ¡Liquidación! Nuevo precio para " + nombre + ": $" + precio);
    }
}

// 4. PROGRAMA PRINCIPAL: Aquí demostramos el POLIMORFISMO.
public class SistemaInventario {
    public static void main(String[] args) {
        // Creamos una lista genérica de tipo 'Producto'
        ArrayList<Producto> inventario = new ArrayList<>();

        // Instanciamos objetos de las subclases (Polimorfismo de asignación)
        inventario.add(new Electronico("Laptop Gaming", 22000.0, 5, 12));
        inventario.add(new Alimento("Caja de Leche", 25.50, 100, "2026-12-01"));
        inventario.add(new Ropa("Chaqueta de Cuero", 1200.0, 20, "L"));
        inventario.add(new Electronico("Audífonos Bluetooth", 1500.0, 15, 6));

        System.out.println("====================================================");
        System.out.println("     SISTEMA DE GESTIÓN DE INVENTARIOS (POO)        ");
        System.out.println("====================================================\n");

        // POLIMORFISMO EN ACCIÓN:
        // Recorremos la lista tratándolos a todos como 'Producto', pero cada uno
        // ejecuta el método 'mostrarDetalles' de su clase correspondiente.
        for (Producto p : inventario) {
            p.mostrarDetalles(); 
            
            // Verificamos si el producto implementa la interfaz de descuento
            if (p instanceof Promocionable) {
                ((Promocionable) p).aplicarDescuento(10); // Aplicamos 10% de descuento
            }
            System.out.println("----------------------------------------------------");
        }
    }
}