package ec.edu.epn.poo.lab8;

// Lab S7 · Parte VI: la tarjeta de regalo ya no hereda un stock que no tiene
public class ProductoDigital extends Producto {
    private final String codigoCanje;

    public ProductoDigital(String nombre, double precio, String codigoCanje) {
        super(nombre, precio);
        this.codigoCanje = codigoCanje;
    }

    public String getCodigoCanje() {
        return codigoCanje;
    }

 // Lab S8 · Parte IV: sin throws. Una tarjeta nunca se queda sin stock:
 // lanza menos que el padre, y eso está permitido
 @Override
 public void vender(int cantidad) {
     if (cantidad <= 0) {
         throw new IllegalArgumentException("Cantidad inválida: " + cantidad);
     }
 }

    @Override
    public boolean isAgotado() {
        return false;                        // nunca se agota
    }

    @Override
    public String getDisponibilidad() {
        return "digital";
    }

    @Override
    public String toString() {
        return super.toString() + " · digital";
    }
}
