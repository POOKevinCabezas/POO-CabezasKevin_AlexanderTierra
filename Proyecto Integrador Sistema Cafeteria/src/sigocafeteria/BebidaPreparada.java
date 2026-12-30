package sigocafeteria;

public class BebidaPreparada extends Producto {
    public static final String TamañoPequeño = "Pequeño";
    public static final String TamañoMediano = "Mediano";
    public static final String TamañoGrande = "Grande";

    private String tamaño;
    private boolean conHielo;
    private Producto[] ingredientes;
    private int[] cantidadesIngredientes;
    private int totalIngredientes;

    public BebidaPreparada(String codigoUnico, String nombre, String categoria,double precio, int stock, int stockMinimo,String tamaño, boolean conHielo, int maxIngredientes) {
        super(codigoUnico, nombre, categoria, precio, stock, stockMinimo);
        setTamano(tamaño);
        this.conHielo = conHielo;

        if (maxIngredientes <= 0) {
            maxIngredientes = 3;
        }
        this.ingredientes = new Producto[maxIngredientes];
        this.cantidadesIngredientes = new int[maxIngredientes];
        this.totalIngredientes = 0;
    }

    public BebidaPreparada(String codigoUnico, String nombre, String categoria, double precio, String tamaño) {
        this(codigoUnico, nombre, categoria, precio, 0, 5, tamaño, false, 3);
    }

    public String getTamaño() {
        return tamaño;
    }

    public boolean isConHielo() {
        return conHielo;
    }

    public int getTotalIngredientes() {
        return totalIngredientes;
    }

    public boolean setTamano(String tamaño) {
        if (tamaño == null || tamaño.equals("")) {
            this.tamaño = TamañoMediano;
            System.out.println("[FALLA] Tamaño vacío. Se asigna Mediano.");
            return false;
        }
        if (tamaño.equalsIgnoreCase(TamañoPequeño)) {
            this.tamaño = TamañoPequeño;
            return true;
        }
        if (tamaño.equalsIgnoreCase(TamañoGrande)) {
            this.tamaño = TamañoGrande;
            return true;
        }
        this.tamaño = TamañoMediano;
        return true;
    }

    public boolean agregarIngrediente(Producto insumo, int cantidadPorBebida) {
        if (insumo == null || cantidadPorBebida <= 0) {
            System.out.println("[FALLA] Ingrediente o cantidad inválida.");
            return false;
        }
        if (totalIngredientes >= ingredientes.length) {
            System.out.println("[FALLA] No caben más ingredientes en la bebida.");
            return false;
        }
        ingredientes[totalIngredientes] = insumo;
        cantidadesIngredientes[totalIngredientes] = cantidadPorBebida;
        totalIngredientes++;
        return true;
    }

    public boolean preparar(int cantidadBebidas) {
        if (cantidadBebidas <= 0) {
            System.out.println("[FALLA] Cantidad a preparar inválida.");
            return false;
        }

        for (int i = 0; i < totalIngredientes; i++) {
            int requerido = cantidadesIngredientes[i] * cantidadBebidas;
            if (ingredientes[i].getStock() < requerido) {
                System.out.println("[FALLA] Falta stock de "
                        + ingredientes[i].getNombre() + " para preparar " + getNombre() + ".");
                return false;
            }
        }

        for (int i = 0; i < totalIngredientes; i++) {
            int requerido = cantidadesIngredientes[i] * cantidadBebidas;
            ingredientes[i].vender(requerido);
        }

        reponer(cantidadBebidas);
        return true;
    }

    private double factorTamaño() {
        if (TamañoGrande.equals(tamaño)) {
            return 1.25;
        }
        if (TamañoPequeño.equals(tamaño)) {
            return 0.90;
        }
        return 1.0;
    }

    @Override
    public double calcularSubtotal(int cantidad) {
        double base = super.calcularSubtotal(cantidad);
        return Math.round(base * factorTamaño() * 100.0) / 100.0;
    }

    public double calcularSubtotal(int cantidad, double descuentoAdicional) {
        if (descuentoAdicional < 0 || descuentoAdicional > 0.50) {
            System.out.println("[FALLA] Descuento adicional fuera de rango (0% - 50%).");
            return calcularSubtotal(cantidad);
        }
        double subtotal = calcularSubtotal(cantidad);
        return Math.round(subtotal * (1.0 - descuentoAdicional) * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        String hielo = conHielo ? "con hielo" : "caliente";
        return super.toString() + " [" + tamaño + ", " + hielo + ", insumos: " + totalIngredientes + "]";
    }
}