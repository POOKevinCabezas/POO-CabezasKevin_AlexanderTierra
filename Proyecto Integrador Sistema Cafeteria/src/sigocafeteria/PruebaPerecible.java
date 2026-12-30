package sigocafeteria;

public class PruebaPerecible 
{
	public static void main(String[] args) 
	{
		ProductoPerecible empanadaporVencer = new ProductoPerecible("Producto100", "Empanada", "Panadería", 1.50, 6, 2, 1);
		ProductoPerecible yogurtfresco = new ProductoPerecible("Producto101", "Yogurt Toni", "Lácteo", 2.00, 10, 3, 6);

		System.out.println("Estado de condición");
		System.out.println(empanadaporVencer);
		System.out.println("¿Empanada por vencer?" + empanadaporVencer.Porvencer());
		System.out.println("Subtotal regular (2): $" + String.format("%.2f", empanadaporVencer.calcularSubtotal(2)));
		System.out.println("Subtotal con promoción: $" + String.format("%.2f", 									empanadaporVencer.calcularSubtotalConPromocion(2)));
		System.out.println("\n" + yogurtfresco);
		System.out.println("¿Yogurt por vencer?" + yogurtfresco.Porvencer());
		System.out.println("Subtotal con promoción : $" + String.format("%.2f", yogurtfresco.calcularSubtotalConPromocion(2)));
		System.out.println("\n Validación interna");
		empanadaporVencer.setdiasParavencer(-2);
		System.out.println("\n Venta y comanda");
		Venta venta = new Venta("Venta020");
		venta.agregarDetalle(new DetalleVenta(empanadaporVencer, 2));
		venta.procesarPago("Efectivo", 10.00);
		venta.mostrarTicket();


		if(venta.isPagada()) 
		{
			Comanda comanda = new Comanda("Comanda-020", venta);
			empanadaporVencer.RetirarporVencimiento();
			System.out.println("Stock final de empanadas: " + empanadaporVencer.getStock());
		}
		
	}

}
