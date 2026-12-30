package sigocafeteria;

import java.util.Scanner;

public class PruebaCajaBebidas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Caja caja = new Caja(20.00);

        Producto cafe = new Producto("P101", "Café en Grano", "Insumos", 1.00, 10, 2);
        ProductoPerecible leche = new ProductoPerecible(
                "P102", "Leche Fresca", "Lácteos", 1.50, 8, 2, 2);

        BebidaPreparada latte = new BebidaPreparada(
                "B201", "Latte Vainilla", "Bebidas", 3.20, 0, 2,
                BebidaPreparada.TamañoGrande, false, 2);
        latte.agregarIngrediente(cafe, 1);
        latte.agregarIngrediente(leche, 2);

        BebidaPreparada americano = new BebidaPreparada(
                "B202", "Americano", "Bebidas", 2.00, 1, 2,
                BebidaPreparada.TamañoMediano, true, 1);
        americano.agregarIngrediente(cafe, 1);

        BebidaPreparada[] catalogoBebidas = { latte, americano };

        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n=== CAJA - BEBIDAS PREPARADAS ===");
            for (int i = 0; i < catalogoBebidas.length; i++) {
                System.out.println((i + 1) + ". " + catalogoBebidas[i]
                        + " | stock listo: " + catalogoBebidas[i].getStock());
            }
            System.out.println("1. Preparar bebida");
            System.out.println("2. Pedir y cobrar bebida");
            System.out.println("3. Cerrar turno");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            while (!sc.hasNextInt()) {
                System.out.print("[FALLA] Ingrese un número: ");
                sc.next();
            }
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.print("Elija bebida (1-" + catalogoBebidas.length + "): ");
                int indice = sc.nextInt() - 1;
                System.out.print("Cantidad a preparar: ");
                int cantidad = sc.nextInt();
                caja.prepararBebida(catalogoBebidas[indice], cantidad);
            } else if (opcion == 2) {
                System.out.print("Elija bebida (1-" + catalogoBebidas.length + "): ");
                int indice = sc.nextInt() - 1;
                System.out.print("Cantidad a pedir: ");
                int cantidad = sc.nextInt();
                caja.prepararYCobrarBebida(catalogoBebidas, indice, cantidad);
            } else if (opcion == 3) {
                caja.cerrarTurno(caja.calcularEfectivoEsperado());
            }
        }

        sc.close();
    }
    
    private static void ejecutarPruebas(Caja caja, Producto cafe, ProductoPerecible leche,
            BebidaPreparada latte, BebidaPreparada americano,
            BebidaPreparada[] catalogoBebidas) {
System.out.println("=== PRUEBAS AUTOMÁTICAS ===");

// 1. Cobro directo con stock listo
caja.cobrarBebida(americano, 1);

// 2. Preparación automática por faltante + cobro (IVA 15%)
caja.prepararYCobrarBebida(catalogoBebidas, 1, 2);

// 3. Preparación explícita descontando insumo perecible (leche)
caja.prepararBebida(latte, 2);

// 4. Falla por falta de insumos
caja.prepararYCobrarBebida(catalogoBebidas, 0, 10);

// 5. Índice fuera de rango
caja.prepararYCobrarBebida(catalogoBebidas, 99, 1);

// 6. Cierre de turno y bloqueo de cobro posterior
caja.cerrarTurno(caja.calcularEfectivoEsperado());
caja.cobrarBebida(americano, 1);

// Reabrir turno para continuar con el menú interactivo si deseas
caja.abrirTurno(20.00);
}
}