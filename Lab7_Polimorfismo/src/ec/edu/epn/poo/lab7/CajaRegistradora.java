package ec.edu.epn.poo.lab7;

import java.util.Locale;
import java.util.Scanner;

public class CajaRegistradora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        Producto[] catalogo = {
            new ProductoFisico("Cuaderno", 2.50, 10),
            new ProductoFisico("Esfero",   0.75, 50),
            new ProductoFisico("Borrador", 0.40, 30),
            new ProductoFisico("Regla",    1.20),        // this(...): stock 0
            new ProductoFisico("Carpeta",  3.10,  8),
            new ProductoPerecible("Yogur", 1.20, 8, 2),   // Desafío 3
            new ProductoDigital("Tarjeta", 10.00, "EPN-2026")
        };
        int[] carrito = new int[catalogo.length];   // unidades compradas
        System.out.println("Catálogo cargado: " + Producto.getCreados()
                + " productos");

        int opcion;
        do {
            System.out.println();
            System.out.println("=== CAJA REGISTRADORA ===");
            System.out.println("1. Ver catálogo");
            System.out.println("2. Agregar producto");
            System.out.println("3. Ver recibo");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            while (!sc.hasNextInt()) {
                System.out.print("Ingrese un número de opción: ");
                sc.next();
            }
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> mostrarCatalogo(catalogo);
                case 2 -> {
                    int codigo;
                    do {
                        System.out.print("Código (1 a " + catalogo.length
                                + "): ");
                        while (!sc.hasNextInt()) {
                            System.out.print("No es un entero. Código: ");
                            sc.next();
                        }
                        codigo = sc.nextInt();
                    } while (codigo < 1 || codigo > catalogo.length);
                    int k = codigo - 1;
                    int cantidad;
                    do {
                        System.out.print("Cantidad: ");
                        while (!sc.hasNextInt()) {
                            System.out.print("No es un entero. Cantidad: ");
                            sc.next();
                        }
                        cantidad = sc.nextInt();
                    } while (cantidad <= 0);
                    Producto p = catalogo[k];
                    if (p.vender(cantidad)) {             // el objeto valida
                        carrito[k] += cantidad;
                        System.out.println("Agregado: " + cantidad
                                + " x " + p.getNombre());
                    } else {
                        System.out.println("No se pudo vender (disponible: "
                                + p.getDisponibilidad() + ")");
                    }
                }
                case 3 -> {
                    double subtotal = 0;
                    System.out.println("------------ RECIBO ------------");
                    for (int i = 0; i < catalogo.length; i++) {
                        if (carrito[i] > 0) {
                            Producto p = catalogo[i];
                            // Desafío 3: un if por tipo (solución provisional;
                            // en la S7 veremos qué hace instanceof y cómo
                            // eliminar este if)
                            double linea = p.calcularSubtotal(carrito[i]);   // cada objeto sabe cobrarse
                            subtotal += linea;
                            System.out.printf(Locale.US,
                                    "%-10s %3d x %5.2f %8.2f%n",
                                    p.getNombre(), carrito[i],
                                    p.getPrecio(), linea);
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
                    System.out.printf(Locale.US, "%-23s %8.2f%n",
                            "Subtotal", subtotal);
                    System.out.printf(Locale.US, "%-23s %8.2f%n",
                            "Descuento", descuento);
                    System.out.printf(Locale.US, "%-23s %8.2f%n",
                            "IVA 15 %", iva);
                    System.out.printf(Locale.US, "%-23s %8.2f%n",
                            "TOTAL", total);
                }
                case 0 -> System.out.println("Gracias por su compra.");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
        sc.close();
    }

    private static void mostrarCatalogo(Producto[] catalogo) {
        System.out.printf("%-4s %-10s %7s %6s%n",
                "Cód", "Producto", "Precio", "Stock");
        for (int i = 0; i < catalogo.length; i++) {
            Producto p = catalogo[i];
            System.out.printf(Locale.US, "%-4d %-10s %7.2f %8s%n",
                    i + 1, p.getNombre(), p.getPrecio(), p.getDisponibilidad());
        }
    }
}
