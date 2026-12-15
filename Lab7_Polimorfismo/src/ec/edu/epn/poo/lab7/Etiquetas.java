package ec.edu.epn.poo.lab7;
 
import java.util.Locale;
 
// Lab S7 · Parte V: la sobrecarga la resuelve el compilador
public class Etiquetas {
    static void imprimir(int x) {
        System.out.println("int: " + x);
    }
 
    static void imprimir(double x) {
        System.out.println("double: " + x);
    }
 
    static void imprimir(Object x) {
        System.out.println("Object: " + x);
    }
 
    static void etiqueta(Producto p) {
        System.out.println("Etiqueta normal: " + p.getNombre());
    }
 
    static void etiqueta(ProductoPerecible p) {
        System.out.println("Etiqueta VENCE PRONTO: " + p.getNombre());
    }
 
    public static void main(String[] args) {
        imprimir(5);
        imprimir(5L);
        imprimir('A');
        imprimir("5");
 
        ProductoPerecible y = new ProductoPerecible("Yogur", 1.20, 8, 2);
        Producto p = y;                       // el mismo objeto
        etiqueta(y);
        etiqueta(p);
 
        Producto c = new ProductoFisico("Cuaderno", 2.50, 10);
        System.out.printf(Locale.US, "%.2f%n", c.calcularSubtotal(2, 0.10));
        System.out.printf(Locale.US, "%.2f%n", y.calcularSubtotal(2, 0.10));
    }
}
