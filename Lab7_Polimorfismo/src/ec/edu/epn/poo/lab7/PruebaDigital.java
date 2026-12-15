package ec.edu.epn.poo.lab7;

public class PruebaDigital {
    public static void main(String[] args) {
        ProductoDigital t = new ProductoDigital("Tarjeta $10", 10.00, "EPN-2026-XYZ");
        System.out.println(t);
        System.out.println("¿Agotada? " + t.isAgotado());
        System.out.println("vender(1): " + t.vender(1));
        //System.out.println("reponer(1000): " + t.reponer(1000));
        System.out.println("vender(1): " + t.vender(1));
        System.out.println(t);
    }
}
