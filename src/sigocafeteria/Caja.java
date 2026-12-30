package sigocafeteria;

public class Caja {
    public static final double IVA = 0.15;

    private double fondoInicial;
    private double ingresosVentas;
    private double efectivoEnCaja;
    private boolean turnoAbierto;
    private int totalTransacciones;

    public Caja(double fondoInicial) {
        if (fondoInicial < 0) {
            System.out.println("[FALLA CAPTURADA] Fondo inicial inválido. Se asigna 0.00.");
            fondoInicial = 0.0;
        }
        this.fondoInicial = redondear(fondoInicial);
        this.ingresosVentas = 0.0;
        this.efectivoEnCaja = this.fondoInicial;
        this.turnoAbierto = true;
        this.totalTransacciones = 0;
    }

    public boolean isTurnoAbierto() {
        return turnoAbierto;
    }

    public double getFondoInicial() {
        return fondoInicial;
    }

    public double getIngresosVentas() {
        return ingresosVentas;
    }

    public double getEfectivoEnCaja() {
        return efectivoEnCaja;
    }

    public int getTotalTransacciones() {
        return totalTransacciones;
    }

    public void abrirTurno(double nuevoFondoInicial) {
        if (turnoAbierto) {
            System.out.println("[FALLA] El turno de caja ya está abierto.");
            return;
        }
        if (nuevoFondoInicial < 0) {
            System.out.println("[FALLA CAPTURADA] Fondo inicial inválido. Se asigna 0.00.");
            nuevoFondoInicial = 0.0;
        }
        this.fondoInicial = redondear(nuevoFondoInicial);
        this.ingresosVentas = 0.0;
        this.efectivoEnCaja = this.fondoInicial;
        this.totalTransacciones = 0;
        this.turnoAbierto = true;
        System.out.println("Turno abierto con fondo inicial: $" + String.format("%.2f", this.fondoInicial));
    }

    public double calcularEfectivoEsperado() {
        return redondear(fondoInicial + ingresosVentas);
    }

    public boolean cobrarProducto(Producto producto, int cantidad) {
        if (!turnoAbierto) {
            System.out.println("[FALLA] No se puede cobrar. El turno de caja está cerrado.");
            return false;
        }
        if (producto == null || cantidad <= 0) {
            System.out.println("[FALLA] Producto o cantidad inválida para el cobro.");
            return false;
        }
        if (!producto.vender(cantidad)) {
            System.out.println("[FALLA] Stock insuficiente para cobrar "
                    + cantidad + " x " + producto.getNombre() + ".");
            return false;
        }

        double subtotal = producto.calcularSubtotal(cantidad);
        double iva = redondear(subtotal * IVA);
        double total = redondear(subtotal + iva);

        System.out.println("Cobro en caja -> " + cantidad + " x " + producto
                + " | Subtotal: $" + String.format("%.2f", subtotal)
                + " | IVA 15%: $" + String.format("%.2f", iva)
                + " | Total: $" + String.format("%.2f", total));

        return registrarIngreso(total);
    }

    public boolean cobrarBebida(BebidaPreparada bebida, int cantidad) {
        if (!turnoAbierto) {
            System.out.println("[FALLA] No se puede cobrar. El turno de caja está cerrado.");
            return false;
        }
        if (bebida == null || cantidad <= 0) {
            System.out.println("[FALLA] Bebida o cantidad inválida para el cobro.");
            return false;
        }
        if (!bebida.vender(cantidad)) {
            System.out.println("[FALLA] Stock insuficiente para cobrar "
                    + cantidad + " x " + bebida.getNombre() + ".");
            return false;
        }

        Producto p = bebida;
        double subtotal = p.calcularSubtotal(cantidad);
        double iva = redondear(subtotal * IVA);
        double total = redondear(subtotal + iva);

        System.out.println("Cobro en caja -> " + cantidad + " x " + bebida
                + " | Subtotal: $" + String.format("%.2f", subtotal)
                + " | IVA 15%: $" + String.format("%.2f", iva)
                + " | Total: $" + String.format("%.2f", total));

        return registrarIngreso(total);
    }

    public boolean elegirYCobrarBebida(BebidaPreparada[] catalogoBebidas, int indice, int cantidad) {
        if (catalogoBebidas == null || indice < 0 || indice >= catalogoBebidas.length) {
            System.out.println("[FALLA] Selección de bebida fuera de rango.");
            return false;
        }

        BebidaPreparada elegida = catalogoBebidas[indice];
        if (elegida == null) {
            System.out.println("[FALLA CAPTURADA] La bebida seleccionada no existe.");
            return false;
        }

        if (elegida.getStock() < cantidad) {
            int faltante = cantidad - elegida.getStock();
            if (!prepararBebida(elegida, faltante)) {
                return false;
            }
        }

        return cobrarBebida(elegida, cantidad);
    }

    public boolean prepararBebida(BebidaPreparada bebida, int cantidad) {
        if (!turnoAbierto) {
            System.out.println("[FALLA] No se puede preparar. El turno de caja está cerrado.");
            return false;
        }
        if (bebida == null || cantidad <= 0) {
            System.out.println("[FALLA] Bebida o cantidad inválida para preparar.");
            return false;
        }

        System.out.println("Preparando " + cantidad + " x " + bebida.getNombre() + "...");
        boolean lista = bebida.preparar(cantidad);
        if (lista) {
            System.out.println("Bebida lista -> " + bebida);
        }
        return lista;
    }

    public boolean prepararYCobrarBebida(BebidaPreparada[] catalogoBebidas, int indice, int cantidad) {
        return elegirYCobrarBebida(catalogoBebidas, indice, cantidad);
    }

    public void cerrarTurno(double efectivoContado) {
        if (!turnoAbierto) {
            System.out.println("[FALLA] El turno de caja ya está cerrado.");
            return;
        }

        double esperado = calcularEfectivoEsperado();
        double diferencia = redondear(efectivoContado - esperado);
        turnoAbierto = false;

        System.out.println("\n=== CIERRE DE TURNO ===");
        System.out.println("Transacciones: " + totalTransacciones);
        System.out.println("Fondo inicial: $" + String.format("%.2f", fondoInicial));
        System.out.println("Ventas (con IVA): $" + String.format("%.2f", ingresosVentas));
        System.out.println("Efectivo esperado: $" + String.format("%.2f", esperado));
        System.out.println("Efectivo contado: $" + String.format("%.2f", efectivoContado));
        System.out.println("Diferencia: $" + String.format("%.2f", diferencia));
    }

    private boolean registrarIngreso(double monto) {
        if (monto < 0) {
            return false;
        }
        ingresosVentas = redondear(ingresosVentas + monto);
        efectivoEnCaja = redondear(efectivoEnCaja + monto);
        totalTransacciones++;
        return true;
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}