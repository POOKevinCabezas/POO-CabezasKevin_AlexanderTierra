package ec.edu.epn.poo.lab7;

public class ProductoDigital extends Producto {
    private final String codigoCanje;

    public ProductoDigital(String nombre, double precio, String codigoCanje) {
        super(nombre, precio);
        this.codigoCanje = codigoCanje;
    }

    public String getCodigoCanje() {
        return codigoCanje;
    }

    @Override
    public boolean vender(int cantidad) {
        return cantidad > 0;
    }

    @Override
    public boolean isAgotado() {
        return false;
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