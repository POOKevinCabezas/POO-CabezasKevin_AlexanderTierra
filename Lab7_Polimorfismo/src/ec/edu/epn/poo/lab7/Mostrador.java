package ec.edu.epn.poo.lab7;

// Lab S7 · Partes II y III: una referencia del padre, un objeto del hijo
public class Mostrador {
    public static void main(String[] args) {
        Producto p = new ProductoPerecible("Yogur", 1.20, 8, 2);  // upcasting
        System.out.println(p.getNombre());          // lo pide el contrato
        System.out.println(p.calcularSubtotal(2));  // ¿quién responde?
        System.out.println(p);                      // ¿qué toString()?

        //System.out.println(p.estaPorVencer());      // Parte II: ¿compila?

        if (p instanceof ProductoPerecible pp) {    // pregunta y convierte
            System.out.println(pp.estaPorVencer());
        }

        Producto c = new ProductoFisico("Cuaderno", 2.50, 10);
        //ProductoPerecible x = (ProductoPerecible) c;   // Parte II: ¿y al ejecutar?
        System.out.println(c);
    }
}