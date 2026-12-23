package ec.edu.epn.poo.lab8;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

// Lab S8 · Parte VI: la caja que avisa
public class CajaRegistradora {

    static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("No es un entero.");
                sc.next();
            }
        }
    }

    public static void main(String[] args) {
        Producto[] catalogo = {
            new ProductoFisico("Cuaderno", 2.50, 10),
            new ProductoFisico("Esfero",   0.75, 50),
            new ProductoFisico("Borrador", 0.40, 30),
            new ProductoFisico("Regla",    1.20),        // this(...): stock 0
            new ProductoFisico("Carpeta",  3.10,  8),
            new ProductoPerecible("Yogur", 1.20, 8, 2),
            new ProductoDigital("Tarjeta", 10.00, "EPN-2026")
        };
        int[] carrito = new int[catalogo.length];   // unidades compradas
        int rechazados = 0;                         // pedidos que lanzaron la excepción
        System.out.println("Catálogo cargado: " + Producto.getCreados()
                + " productos");

        try (Scanner sc = new Scanner(System.in)) {
            sc.useLocale(Locale.US);
            int opcion;
            do {
                System.out.println();
                System.out.println("=== CAJA REGISTRADORA ===");
                System.out.println("1. Ver catálogo");
                System.out.println("2. Agregar producto");
                System.out.println("3. Ver recibo");
                System.out.println("0. Salir");
                opcion = leerEntero(sc, "Opción: ");

                switch (opcion) {
                    case 1 -> mostrarCatalogo(catalogo);
                    case 2 -> {
                        int codigo;
                        do {
                            codigo = leerEntero(sc, "Código (1 a " + catalogo.length + "): ");
                        } while (codigo < 1 || codigo > catalogo.length);
                        int k = codigo - 1;
                        int cantidad;
                        do {
                            cantidad = leerEntero(sc, "Cantidad: ");
                        } while (cantidad <= 0);
                        Producto p = catalogo[k];
                        try {
                            p.vender(cantidad);
                            carrito[k] += cantidad;
                            System.out.println("Agregado: " + cantidad
                                    + " x " + p.getNombre());
                        } catch (StockInsuficienteException e) {
                            rechazados++;
                            System.out.println(e.getMessage() + " → puede llevar "
                                    + e.getDisponible());
                        }
                    }
                    case 3 -> mostrarRecibo(catalogo, carrito, rechazados);
                    case 0 -> System.out.println("Gracias por su compra.");
                    default -> System.out.println("Opción inválida.");
                }
            } while (opcion != 0);
        }
    }

    private static void mostrarRecibo(Producto[] catalogo, int[] carrito,
                                      int rechazados) {
        double subtotal = 0;
        System.out.println("------------ RECIBO ------------");
        for (int i = 0; i < catalogo.length; i++) {
            if (carrito[i] > 0) {
                Producto p = catalogo[i];
                double linea = p.calcularSubtotal(carrito[i]);
                subtotal += linea;
                System.out.printf(Locale.US, "%-10s %3d x %5.2f %8.2f%n",
                        p.getNombre(), carrito[i], p.getPrecio(), linea);
            }
        }
        double porcentaje;
        if (subtotal >= 100) {
            porcentaje = 0.10;
        } else if (subtotal >= 50) {
            porcentaje = 0.05;
        } else {
            porcentaje = 0.0;
        }
        double descuento = subtotal * porcentaje;
        double iva = (subtotal - descuento) * Producto.IVA;
        double total = subtotal - descuento + iva;
        System.out.println("--------------------------------");
        System.out.printf(Locale.US, "%-23s %8.2f%n", "Subtotal", subtotal);
        System.out.printf(Locale.US, "%-23s %8.2f%n", "Descuento", descuento);
        System.out.printf(Locale.US, "%-23s %8.2f%n", "IVA 15 %", iva);
        System.out.printf(Locale.US, "%-23s %8.2f%n", "TOTAL", total);
        System.out.println("Pedidos rechazados: " + rechazados);
    }

    private static void mostrarCatalogo(Producto[] catalogo) {
        System.out.printf("%-4s %-10s %7s %8s%n",
                "Cód", "Producto", "Precio", "Stock");
        for (int i = 0; i < catalogo.length; i++) {
            Producto p = catalogo[i];
            System.out.printf(Locale.US, "%-4d %-10s %7.2f %8s%n",
                    i + 1, p.getNombre(), p.getPrecio(), p.getDisponibilidad());
        }
    }
}